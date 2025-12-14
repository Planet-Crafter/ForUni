import { useEffect, useState } from "react";

// Anzeige und Verwaltung der Netze, die der aktuellen Person zur Bergung zugewiesen sind
export default function MyNets({ person }) {
  const [nets, setNets] = useState([]);
  const [selectedIds, setSelectedIds] = useState([]);
  const [message, setMessage] = useState("");

  const currentPerson = person?.id
    ? person
    : {
        id: localStorage.getItem("personId") || "",
        name: localStorage.getItem("personName") || "",
        phoneNumber: localStorage.getItem("phoneNumber") || "",
      };

  useEffect(() => {
    async function fetchMyNets() {
      if (!currentPerson.id) return;
      try {
        const res = await fetch(`http://localhost:8080/api/nets/recovering/${currentPerson.id}`);
        if (!res.ok) {
          const errorJson = await res.json().catch(() => null);
          setMessage("❌ Fehler beim Laden: " + (errorJson?.error || `Fehlercode ${res.status}`));
          setNets([]);
          return;
        }
        const data = await res.json();
        setNets(data);
      } catch (err) {
        setMessage("❌ Netzwerkfehler: " + err.message);
        setNets([]);
      }
    }
    fetchMyNets();
  }, [currentPerson]);

  const openNets = nets.filter(net => net.status === "BERGUNG_BEVORSTEHEND");
  const closedNets = nets.filter(net =>
    net.status === "GEBORGEN" || net.status === "VERSCHOLLEN"
  );

  function toggle(id) {
    setSelectedIds(prev =>
      prev.includes(id) ? prev.filter(x => x !== id) : [...prev, id]
    );
  }

  async function markAs(status) {
    let successCount = 0;
    let errorCount = 0;

    for (const id of selectedIds) {
      if (!currentPerson.name || !currentPerson.phoneNumber) {
        setMessage("❌ Name und Telefonnummer erforderlich");
        errorCount++;
        continue;
      }

      const payload = { name: currentPerson.name, phoneNumber: currentPerson.phoneNumber };
      const endpoint = status === "GEBORGEN"
        ? `/api/nets/${id}/recover`
        : `/api/nets/${id}/missing`;

      try {
        const res = await fetch(`http://localhost:8080${endpoint}`, {
          method: "PUT",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify(payload),
        });

        if (!res.ok) {
          const errorJson = await res.json().catch(() => null);
          setMessage(`❌ Fehler bei Netz #${id}: ${errorJson?.error || `Fehlercode ${res.status}`}`);
          errorCount++;
          continue;
        }

        successCount++;
      } catch (err) {
        setMessage(`❌ Netzwerkfehler bei Netz #${id}: ${err.message}`);
        errorCount++;
      }
    }

    setMessage(
      `✅ ${successCount} Netz(e) als ${status === "GEBORGEN" ? "geborgen" : "verschollen"} markiert` +
        (errorCount > 0 ? ` – ❌ ${errorCount} Fehler` : "")
    );
    setSelectedIds([]);
  }

  return (
    <div>
      <h3>Meine Netze</h3>

      {/* Wenn keine Telefonnummer vorhanden ist → Hinweis */}
      {!currentPerson.phoneNumber ? (
        <p>Sie müssen sich einloggen (Name + Telefonnummer)</p>
      ) : (
        <>
          {openNets.length === 0 ? (
            <p>Keine offenen Netze zur Bergung</p>
          ) : (
            <form onSubmit={(e) => e.preventDefault()}>
              <table style={{ borderCollapse: "collapse", width: "100%", marginBottom: "1rem" }}>
                <thead>
                  <tr>
                    <th style={{ border: "1px solid #ccc", padding: "0.5rem" }}>Auswahl</th>
                    <th style={{ border: "1px solid #ccc", padding: "0.5rem" }}>Netz-ID</th>
                    <th style={{ border: "1px solid #ccc", padding: "0.5rem" }}>GPS</th>
                    <th style={{ border: "1px solid #ccc", padding: "0.5rem" }}>Größe</th>
                  </tr>
                </thead>
                <tbody>
                  {openNets.map(net => (
                    <tr key={net.id}>
                      <td style={{ border: "1px solid #ccc", padding: "0.5rem" }}>
                        <input
                          type="checkbox"
                          checked={selectedIds.includes(net.id)}
                          onChange={() => toggle(net.id)}
                        />
                      </td>
                      <td style={{ border: "1px solid #ccc", padding: "0.5rem" }}>#{net.id}</td>
                      <td style={{ border: "1px solid #ccc", padding: "0.5rem" }}>{net.gpsCoordinates}</td>
                      <td style={{ border: "1px solid #ccc", padding: "0.5rem" }}>{net.estimatedSize}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
              <button
                onClick={() => markAs("GEBORGEN")}
                disabled={!currentPerson.name || !currentPerson.phoneNumber}
              >
                Als geborgen markieren
              </button>
              <button
                onClick={() => markAs("VERSCHOLLEN")}
                disabled={!currentPerson.name || !currentPerson.phoneNumber}
                style={{ marginLeft: "1rem" }}
              >
                Als verschollen melden
              </button>
            </form>
          )}

          {closedNets.length > 0 && (
            <>
              <h4 style={{ marginTop: "2rem" }}>Bereits abgeschlossene Netze</h4>
              <table style={{ borderCollapse: "collapse", width: "100%" }}>
                <thead>
                  <tr>
                    <th style={{ border: "1px solid #ccc", padding: "0.5rem" }}>Netz-ID</th>
                    <th style={{ border: "1px solid #ccc", padding: "0.5rem" }}>GPS</th>
                    <th style={{ border: "1px solid #ccc", padding: "0.5rem" }}>Größe</th>
                    <th style={{ border: "1px solid #ccc", padding: "0.5rem" }}>Status</th>
                  </tr>
                </thead>
                <tbody>
                  {closedNets.map(net => (
                    <tr key={net.id}>
                      <td style={{ border: "1px solid #ccc", padding: "0.5rem" }}>#{net.id}</td>
                      <td style={{ border: "1px solid #ccc", padding: "0.5rem" }}>{net.gpsCoordinates}</td>
                      <td style={{ border: "1px solid #ccc", padding: "0.5rem" }}>{net.estimatedSize}</td>
                      <td style={{ border: "1px solid #ccc", padding: "0.5rem" }}>{net.status}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </>
          )}
        </>
      )}

      {message && (
        <p style={{ color: message.startsWith("❌") ? "red" : "green" }}>
          {message}
        </p>
      )}
    </div>
  );
}
