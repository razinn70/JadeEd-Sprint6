## Deploy

Ensure feature/0-deployment branch is up-to-date with main:

1. git checkout feature/0-deployment
2. git pull origin feature/0-deployment
3. git merge main
4. git push origin feature/0-deployment

To deploy:

1. Make sure your school VPN is running
2. Make sure Docker is open
3. ssh socs@jade.socs.uoguelph.ca
4. Enter password (check Discord #sprint-1 pinned messages)
5. cd JadeEd
6. git checkout feature/0-deployment
7. git pull origin feature/0-deployment
8. sudo docker compose -f compose.deploy.yml down -v
9. sudo docker compose -f compose.deploy.yml up --build -d
10. Go to https://cis3760.socs.uoguelph.ca/jade to verify

## Python Script

To read odef_v3_0_1.csv:

1. Re-build containers: `docker compose down -v && docker compose up --build -d`
2. Run import script: `docker exec -it educational-facilities-landscape-python-1 poetry run python import_csv.py`
3. Locate `init.sql` in `./database/`
4. If changes made to `init.sql`, re-build stack again or else changes will not take place.