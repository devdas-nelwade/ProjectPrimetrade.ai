import api from "../api";
import { useEffect, useState } from "react";

export default function Notes() {
  const [notes, setNotes] = useState([]);
  const [title, setTitle] = useState("");
  const [content, setContent] = useState("");

  const loadNotes = async () => {
    const res = await api.get("/notes");
    setNotes(res.data);
  };

  const createNote = async () => {
    await api.post("/notes", { title, content });
    setTitle("");
    setContent("");
    loadNotes();
  };

  const deleteNote = async (id) => {
    await api.delete(`/notes/${id}`);
    loadNotes();
  };

  useEffect(() => {
    loadNotes();
  }, []);

  return (
    <div>
      <h2>My Notes</h2>
      <input placeholder="Title" value={title} onChange={e => setTitle(e.target.value)} />
      <input placeholder="Content" value={content} onChange={e => setContent(e.target.value)} />
      <button onClick={createNote}>Add</button>

      <ul>
        {notes.map(n => (
          <li key={n.id}>
            <b>{n.title}</b> - {n.content}
            <button onClick={() => deleteNote(n.id)}>X</button>
          </li>
        ))}
      </ul>
    </div>
  );
}
