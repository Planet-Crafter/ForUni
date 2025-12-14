import { useEffect, useState } from "react";

// 'Admin-Ansicht' zur Anzeige und Löschung aller Geisternetze und Personen.
export default function MySQLView() {
  const [nets, setNets] = useState([]);
  const [selectedNets, setSelectedNets] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/api/nets")
      .then(res => {
        if (!res.ok) throw new Error("Fehler beim Laden der Netze");
        return res.json();
      })
      .then(setNets)
      .catch(err => console.error("❌ Netz-Fehler:", err));
  }, []);

  const toggleNet = (id) => {
    setSelectedNets(prev =>
      prev.includes(id) ? prev.filter(i => i !== id) : [...prev, id]
    );
  };

  const deleteSelected = () => {
    selectedNets.forEach(id => {
      fetch(`http://localhost:8080/api/nets/${id}`, { method: "DELETE" })
        .then(res => {
          if (!res.ok) {
            return res.json().then(err => {
              console.error(`❌ Fehler bei Netz ${id}:`, err.error || `Fehlercode ${res.status}`);
            });
          }
        })
        .catch(err => console.error(`❌ Netzwerkfehler beim Löschen von Netz ${id}:`, err));
    });
    setTimeout(() => window.location.reload(), 500);
  };

  const deleteAll = () => {
    fetch("http://localhost:8080/api/nets/delete/all", { method: "DELETE" })
      .catch(err => console.error("❌ Netzwerkfehler beim Löschen aller Netze:", err));

    fetch("http://localhost:8080/api/persons/delete/all", { method: "DELETE" })
      .catch(err => console.error("❌ Netzwerkfehler beim Löschen aller Personen:", err));

    setTimeout(() => window.location.reload(), 500);
  };

  return (
    <div>
      <h3>📦 MySQL-Datenbank (Admin)</h3>

      <table
        border="1"
        cellPadding="6"
        style={{ borderCollapse: "collapse", marginBottom: "1rem", width: "100%" }}
      >
        <thead>
          <tr>
            <th>✔️</th>
            <th>ID</th>
            <th>Koordinaten</th>
            <th>Status</th>
            <th>Größe</th>
            <th>Meldende Person</th>
            <th>Bergende Person</th>
            <th>Verschollen gemeldet von</th>
          </tr>
        </thead>
        <tbody>
          {nets.map(net => (
            <tr key={net.id}>
              <td>
                <input type="checkbox" onChange={() => toggleNet(net.id)} />
              </td>
              <td>{net.id}</td>
              <td>{net.gpsCoordinates}</td>
              <td>{net.status}</td>
              <td>{net.estimatedSize || "- - -"}</td>
              <td>
                {net.reportingName || "- - -"}<br />
                {net.reportingPhone || "- - -"}
              </td>
              <td>
                {net.recoveringName || "- - -"}<br />
                {net.recoveringPhone || "- - -"}
              </td>
              <td>
                {net.status === "VERSCHOLLEN" ? (
                  <>
                    {net.missingReportingName || "- - -"}<br />
                    {net.missingReportingPhone || "- - -"}
                  </>
                ) : "- - -"}
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      <button onClick={deleteSelected} style={{ marginRight: "1rem" }}>
        Ausgewählte löschen
      </button>
      <button onClick={deleteAll}>
        Alles löschen
      </button>
    </div>
  );
}
