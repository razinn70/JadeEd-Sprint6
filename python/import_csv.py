import pandas as pd
import os

CSV_FILE = os.getenv("CSV_FILE", "odef_v3_0_1.csv")
TABLE_NAME = os.getenv("TABLE_NAME", "facilities")
OUTPUT_FILE = os.getenv("OUTPUT_FILE", "/output/init.sql")

df = pd.read_csv(CSV_FILE)

with open(OUTPUT_FILE, "w") as f:
    f.write(f"CREATE TABLE IF NOT EXISTS {TABLE_NAME} (\n")
    cols = []
    for col, dtype in df.dtypes.items():
        if dtype == "int64":
            sql_type = "INT"
        elif dtype == "float64":
            sql_type = "FLOAT"
        else:
            sql_type = "TEXT"
        cols.append(f"  `{col}` {sql_type}")
    f.write(",\n".join(cols))
    f.write("\n);\n\n")

    for _, row in df.iterrows():
        values = ", ".join(
            "NULL" if pd.isna(v) else f"'{str(v).replace(chr(39), chr(39)*2)}'"
            for v in row
        )
        f.write(f"INSERT INTO {TABLE_NAME} VALUES ({values});\n")

print(f"Written to {OUTPUT_FILE}")