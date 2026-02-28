import React from 'react';

function App() {
  return (
    <div style={{
      maxWidth: '800px',
      margin: '0 auto',
      padding: '40px 20px',
      fontFamily: 'Georgia, serif',
      lineHeight: '1.8',
      color: '#333'
    }}>
      <h1 style={{ textAlign: 'center', marginBottom: '40px' }}>
        (our project name)
      </h1>

      <p style={{ textAlign: 'justify'}}>
        Your education affects how you think, what opportunities you have, how you act,
        and impacts your role in society. That is why education planning is important.
        To plan educational facilities effectively, we must ask ourselves what facilities
        exist, where they are, which communities have access to them, and how that differs
        across Canada. As of today, the answer to those questions depends on large datasets
        and raw tables. That process is slow, repetitive, and difficult to summarize for
        education ministry decision-makers.
      </p>

      <p style={{ textAlign: 'justify'}}>
        (our project name) addresses this by turning Statistics Canada's ODEF dataset into
        clear visuals and comparisons in one place. It features a filterable interactive map
        that plots facilities by latitude/longitude which stays readable from a national
        perspective through clustering. It also has a grouped bar chart that compares facility
        counts by type across selected provinces and territories. Analysts can spot gaps
        quickly and produce clear visuals and summary numbers for reports and briefings,
        rather than repeatedly filtering, recounting, and staring at massive tables.
      </p>

      <p style={{ textAlign: 'justify'}}>
        Our target users are provincial education analysts and planning teams who need fast,
        consistent educational facilities comparisons across provinces and territories.
        (our project name) focuses on ODEF-based mapping and facility-type comparison charts.
        It does not include enrollment/capacity forecasting, facility ratings, or editing
        facility records.
      </p>

      <p style={{ fontWeight: 'bold', textAlign: 'center', marginTop: '40px' }}>
        We need your support for (our project name) so education planning teams can make
        faster, evidence-based decisions using facility data across Canada.
      </p>
    </div>
  );
}

export default App;