import { useState } from "react";
import PersonBar from "./components/PersonBar";
import NetReportForm from "./components/NetReportForm";
import AllNetsTable from "./components/AllNetsTable";
import MyNets from "./components/MyNets";
import MySQLView from "./components/MySQLView";

// Hauptkomponente der Anwendung
function App() {
  // Lädt die 'eingeloggte' Person aus localStorage
  const [person, setPerson] = useState({
    id: localStorage.getItem("personId") || "",
    name: localStorage.getItem("personName") || "",
    phoneNumber: localStorage.getItem("phoneNumber") || "",
  });

  // Aktiver Tab (report, list, mine, mysql)
  const [activeTab, setActiveTab] = useState("report");

  // Hilfsfunktion für Button-Styling
  const tabButtonStyle = (tab) => ({
    marginRight: "0.5rem",
    padding: "0.5rem 1rem",
    border: "1px solid #ccc",
    borderRadius: "4px",
    backgroundColor: activeTab === tab ? "#007BFF" : "#f0f0f0", // Blau für aktiven Tab
    color: activeTab === tab ? "#fff" : "#000",                 // Weißer Text bei aktivem Tab
    cursor: "pointer",
  });

  // UI: Seitenaufbau mit Navigation und dynamischem Inhalt
  return (
    <div style={{ padding: "2rem", fontFamily: "Arial, sans-serif" }}>
      <h2>Ghost-Net-Fishing</h2>

      {/* Personenleiste zur Anzeige und Bearbeitung */}
      <PersonBar person={person} onPersonChange={setPerson} />

      {/* Navigation zwischen den Tabs */}
      <div style={{ marginTop: "1rem", marginBottom: "1rem" }}>
        <button style={tabButtonStyle("report")} onClick={() => setActiveTab("report")}>
          Geisternetz melden
        </button>
        <button style={tabButtonStyle("list")} onClick={() => setActiveTab("list")}>
          Gemeldete Geisternetze
        </button>
        <button style={tabButtonStyle("mine")} onClick={() => setActiveTab("mine")}>
          Meine Geisternetze
        </button>
        <button style={tabButtonStyle("mysql")} onClick={() => setActiveTab("mysql")}>
          Zum Testen
        </button>
      </div>

      {/* Inhalt je nach ausgewähltem Tab */}
      {activeTab === "report" && <NetReportForm person={person} />}
      {activeTab === "list" && <AllNetsTable person={person} />}
      {activeTab === "mine" && <MyNets person={person} />}
      {activeTab === "mysql" && <MySQLView />}
    </div>
  );
}

export default App;
