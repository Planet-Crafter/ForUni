import { useEffect, useState } from "react";

// Komponente zur Anzeige aller offenen Geisternetze mit Mehrfachauswahl
export default function AllNetsTable({ person }) {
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

  async function fetchAll() {
    try {
      const res = await fetch("http://localhost:8080/api/nets/status/GEMELDET");
      if (!res.ok) {
        const errorJson = await res.json().catch(() => null);
        setMessage("❌ Fehler beim Laden: " + (errorJson?.error || `Fehlercode ${res.status}`));
        return;
      }
      const data = await res.json();
      setNets(Array.isArray(data) ? data : []);
    } catch (err) {
      setMessage("❌ Netzwerkfehler: " + err.message);
      setNets([]);
    }
  }

  useEffect(() => {
    fetchAll();
  }, []);

  function toggleSelection(id) {
    setSelectedIds(prev =>
      prev.includes(id) ? prev.filter(x => x !== id) : [...prev, id]
    );
  }

  async function markSelectedAsMissing() {
    let successCount = 0;
    let errorCount = 0;

    for (const id of selectedIds) {
      if (!currentPerson.name || !currentPerson.phoneNumber) {
        setMessage("❌ Name und Telefonnummer erforderlich");
        errorCount++;
        continue;
      }

      const payload = { name: currentPerson.name, phoneNumber: currentPerson.phoneNumber };
      try {
        const res = await fetch(`http://localhost:8080/api/nets/${id}/missing`, {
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
      `✅ ${successCount} Netz(e) als verschollen gemeldet` +
        (errorCount > 0 ? ` – ❌ ${errorCount} Fehler` : "")
    );
    setSelectedIds([]);
    fetchAll();
  }

  async function assignSelectedForRecovery() {
    let successCount = 0;
    let errorCount = 0;

    for (const id of selectedIds) {
      if (!currentPerson.name || !currentPerson.phoneNumber) {
        setMessage("❌ Name und Telefonnummer erforderlich");
        errorCount++;
        continue;
      }

      const payload = { name: currentPerson.name, phoneNumber: currentPerson.phoneNumber };
      try {
        const res = await fetch(`http://localhost:8080/api/nets/${id}/assign`, {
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
      `✅ ${successCount} Netz(e) zur Bergung eingetragen` +
        (errorCount > 0 ? ` – ❌ ${errorCount} Fehler` : "")
    );
    setSelectedIds([]);
    fetchAll();
  }

  return (
    <div>
      <h3>Alle Geisternetze (noch offen)</h3>
      {message && (
        <p style={{ color: message.startsWith("❌") ? "red" : "green" }}>
          {message}
        </p>
      )}
      <form onSubmit={(e) => e.preventDefault()}>
        <table border="1" cellPadding="6" style={{ borderCollapse: "collapse", width: "100%" }}>
          <thead>
            <tr>
              <th>✔️</th>
              <th>ID</th>
              <th>GPS-Koordinaten</th>
              <th>Status</th>
            </tr>
          </thead>
          <tbody>
            {nets.map(net => (
              <tr key={net.id}>
                <td>
                  <input
                    type="checkbox"
                    checked={selectedIds.includes(net.id)}
                    onChange={() => toggleSelection(net.id)}
                  />
                </td>
                <td>{net.id}</td>
                <td>{net.gpsCoordinates}</td>
                <td>{net.status}</td>
              </tr>
            ))}
          </tbody>
        </table>

        {/* */}
        <div style={{ marginTop: "1rem" }}>
          {nets.length === 0 ? (
            <p>Keine offenen Netze zur Bergung</p>
          ) : (
            <>
              <button
                onClick={assignSelectedForRecovery}
                disabled={!currentPerson.phoneNumber}
              >
                Ausgewählte zur Bergung eintragen
              </button>
              <button
                onClick={markSelectedAsMissing}
                disabled={!currentPerson.phoneNumber}
                style={{ marginLeft: "1rem" }}
              >
                Ausgewählte als verschollen melden
              </button>
            </>
          )}

          {/* Hinweis falls keine Telefonnummer */}
          {!currentPerson.phoneNumber && (
            <p style={{ color: "gray", marginTop: "0.5rem" }}>
              ℹ️ Sie müssen sich einloggen um Aktionen durchführen zu können (Name + Telefonnummer).
            </p>
          )}
        </div>
      </form>
    </div>
  );
}
