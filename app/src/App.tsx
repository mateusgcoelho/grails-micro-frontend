import { useEffect, useState } from "react";

type WebhookConfig = {
  id: string;
  url: string;
  events: string[];
  enabled: boolean;
  penalized: boolean;
};

type AppPageState = {
  loading: boolean;
  webhooks: WebhookConfig[];
};

function App() {
  const [pageState, setPageState] = useState<AppPageState>({
    loading: true,
    webhooks: [],
  });

  useEffect(() => {
    const loadFakeData = async () => {
      setPageState((p) => ({ ...p, loading: true }));

      const response = await fetch("http://localhost:8080/api", {
        method: "GET",
        credentials: "include",
      });
      if (!response.ok) {
        console.error("Failed to fetch protected data");
        return;
      }

      const data = await response.json();

      setPageState((p) => ({
        ...p,
        loading: false,
        webhooks: data.map((item: any) => ({
          id: item.id,
          url: item.url,
          events: item.events,
          enabled: item.enabled,
          penalized: item.penalized,
        })),
      }));
    };

    loadFakeData();
  }, []);

  return (
    <>
      <main className="h-full w-full flex-1 flex flex-col">
        <section className="p-8 flex-1 w-full">
          <div>
            <h1 className="text-3xl font-bold p-4">Webhook Configurations</h1>
          </div>

          <div>
            <table>
              <thead>
                <tr>
                  <th>ID</th>
                  <th>URL</th>
                  <th>Events</th>
                  <th>Enabled</th>
                  <th>Penalized</th>
                </tr>
              </thead>
              <tbody>
                {pageState.loading && (
                  <tr>
                    <td colSpan={5}>Loading...</td>
                  </tr>
                )}
                {!pageState.loading &&
                  pageState.webhooks.map((webhook) => (
                    <tr key={webhook.id}>
                      <td>{webhook.id}</td>
                      <td>{webhook.url}</td>
                      <td>{webhook.events.join(", ")}</td>
                      <td>{webhook.enabled ? "Yes" : "No"}</td>
                      <td>{webhook.penalized ? "Yes" : "No"}</td>
                    </tr>
                  ))}
              </tbody>
            </table>
          </div>
        </section>
      </main>
    </>
  );
}

export default App;
