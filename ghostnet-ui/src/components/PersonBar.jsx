import { useState, useEffect } from "react";

// Komponente zur Anzeige und Bearbeitung der aktuellen Person (meldende Person)
export default function PersonBar({ person, onPersonChange }) {
  const [name, setName] = useState(person.name || "");
  const [phoneNumber, setPhoneNumber] = useState(person.phoneNumber || "");
  const [isEditing, setIsEditing] = useState(false);
  const [message, setMessage] = useState("");

  useEffect(() => {
    setName(person.name || "");
    setPhoneNumber(person.phoneNumber || "");
  }, [person]);

  function isValidPhoneNumber(number) {
    return number === "" || /^\+[1-9]\d{1,14}$/.test(number);
  }

  async function savePerson() {
    const trimmedName = name.trim();
    const trimmedPhone = phoneNumber.trim();

    if (!trimmedName) {
      setMessage("❌ Bitte Name eingeben");
      return;
    }

    if (!isValidPhoneNumber(trimmedPhone)) {
      setMessage("❌ Ungültige Telefonnummer");
      return;
    }

    try {
      const res = await fetch("http://localhost:8080/api/persons/resolve/reporting", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ name: trimmedName, phoneNumber: trimmedPhone }),
      });

      if (!res.ok) {
        const errorText = await res.text();
        throw new Error(errorText || `Fehlercode ${res.status}`);
      }

      const data = await res.json();

      localStorage.setItem("personId", data.id);
      localStorage.setItem("personName", data.name);
      localStorage.setItem("phoneNumber", data.phoneNumber || "");

      onPersonChange?.({
        id: data.id,
        name: data.name,
        phoneNumber: data.phoneNumber || "",
      });

      setMessage("✅ Meldende Person gespeichert");
    } catch (err) {
      console.error("❌ Fehler beim Speichern:", err.message);
      setMessage("❌ Fehler: " + err.message);
    }

    setIsEditing(false);
  }

  function handleButtonClick() {
    if (isEditing) {
      savePerson();
    } else {
      setIsEditing(true);
      setMessage("");
    }
  }

  return (
    <div style={{ padding: "1rem", backgroundColor: "#f0f0f0", borderBottom: "1px solid #ccc" }}>
      <label style={{ marginRight: "1rem" }}>
        Name:
        <input
          type="text"
          value={name}
          onChange={(e) => setName(e.target.value)}
          disabled={!isEditing}
          style={{ marginLeft: "0.5rem" }}
        />
      </label>
      <label>
        Telefonnummer:
        <input
          type="text"
          value={phoneNumber}
          onChange={(e) => setPhoneNumber(e.target.value)}
          disabled={!isEditing}
          placeholder="+123456789"
          style={{ marginLeft: "0.5rem" }}
        />
      </label>
      <button onClick={handleButtonClick} style={{ marginLeft: "1rem" }}>
        {isEditing ? "Speichern" : "Ändern"}
      </button>
      {message && <p style={{ marginTop: "0.5rem" }}>{message}</p>}
    </div>
  );
}
