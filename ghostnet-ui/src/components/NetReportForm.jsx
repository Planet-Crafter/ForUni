import { useState } from "react";

// Formular zum Melden eines neuen Geisternetzes
export default function NetReportForm({ person }) {
  const [gpsCoordinates, setGpsCoordinates] = useState("");
  const [estimatedSize, setEstimatedSize] = useState("KLEIN");
  const [message, setMessage] = useState("");

  // Fallback: Person aus localStorage ziehen, falls nicht über Props gesetzt
  const currentPerson = person?.id
    ? person
    : {
        id: localStorage.getItem("personId") || "",
        name: localStorage.getItem("personName") || "",
        phoneNumber: localStorage.getItem("phoneNumber") || "",
      };

  // Validierung nach E.164
  function isValidPhoneNumber(number) {
    return number === "" || /^\+[1-9]\d{1,14}$/.test(number);
  }

  async function handleSubmit(e) {
    e.preventDefault();

    // Name Pflicht
    if (!currentPerson.name || currentPerson.name.trim() === "") {
      setMessage("❌ Bitte einen Namen eingeben (anonyme Meldung ohne Telefonnummer möglich)");
      return;
    }

    // Telefonnummer optional, aber wenn angegeben → prüfen
    if (!isValidPhoneNumber(currentPerson.phoneNumber)) {
      setMessage("❌ Ungültige Telefonnummer (E.164-Format)");
      return;
    }

    // Payload für das Backend
    const payload = {
      gpsCoordinates,
      estimatedSize,
      personName: currentPerson.name.trim(),
      phoneNumber: currentPerson.phoneNumber.trim(),
    };

    try {
      const res = await fetch("http://localhost:8080/api/nets/report", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload),
      });

      if (!res.ok) {
        const errorJson = await res.json().catch(() => null);
        setMessage("❌ Fehler: " + (errorJson?.error || `Fehlercode ${res.status}`));
        return;
      }

      const data = await res.json();
      setMessage(`✅ Netz erfolgreich gemeldet (ID: ${data.id})`);
      setGpsCoordinates(""); // Eingabefeld zurücksetzen
      setEstimatedSize("KLEIN"); // Dropdown zurücksetzen
    } catch (err) {
      setMessage("❌ Netzwerkfehler: " + err.message);
    }
  }

  return (
    <form onSubmit={handleSubmit} style={{ marginTop: "1rem" }}>
      <h3>Geisternetz melden</h3>
      <div>
        <label>GPS-Koordinaten:</label>
        <input
          type="text"
          value={gpsCoordinates}
          onChange={(e) => setGpsCoordinates(e.target.value)}
          required
        />
      </div>
      <div>
        <label>Größe:</label>
        <select value={estimatedSize} onChange={(e) => setEstimatedSize(e.target.value)}>
          <option value="KLEIN">Klein</option>
          <option value="MITTEL">Mittel</option>
          <option value="GROSS">Groß</option>
        </select>
      </div>
      <button type="submit">Netz melden</button>
      {message && (
        <p style={{ color: message.startsWith("❌") ? "red" : "green" }}>
          {message}
        </p>
      )}
    </form>
  );
}
