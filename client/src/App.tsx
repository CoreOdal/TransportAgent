import { useState } from 'react'
import ChatInput from './components/ChatInput'
import './App.css'

function App() {
  const [lastQuestion, setLastQuestion] = useState('')

  function handleQuestionSubmit(question: string) {
    setLastQuestion(question)
  }

  return (
    <main className="app-shell">
      <header className="topbar">
        <a className="brand" href="/" aria-label="Track home">
          <span className="brand-mark" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none">
              <path d="M7 3.75h10a2.25 2.25 0 0 1 2.25 2.25v9A2.25 2.25 0 0 1 17 17.25H7A2.25 2.25 0 0 1 4.75 15V6A2.25 2.25 0 0 1 7 3.75Z" />
              <path d="M8 7.25h8M8 11h.01M16 11h.01M8 17.25l-1.5 3m9.5-3 1.5 3M5 14h14" />
            </svg>
          </span>
          <span>track</span>
        </a>
        <span className="service-label">
          <span className="service-dot" />
          Train assistant
        </span>
      </header>

      <section className="chat-home" aria-labelledby="welcome-heading">
        <div className="welcome-icon" aria-hidden="true">
          <svg viewBox="0 0 24 24" fill="none">
            <path d="M7 3.75h10a2.25 2.25 0 0 1 2.25 2.25v9A2.25 2.25 0 0 1 17 17.25H7A2.25 2.25 0 0 1 4.75 15V6A2.25 2.25 0 0 1 7 3.75Z" />
            <path d="M8 7.25h8M8 11h.01M16 11h.01M8 17.25l-1.5 3m9.5-3 1.5 3M5 14h14" />
          </svg>
        </div>
        <p className="eyebrow">YOUR JOURNEY, MADE EASIER</p>
        <h1 id="welcome-heading">Where would you like to go?</h1>
        <p className="welcome-copy">
          Ask me about train routes, service alerts, or planning your next trip.
        </p>

        <ChatInput onSubmit={handleQuestionSubmit} />

        {lastQuestion && (
          <div className="question-preview" role="status">
            <span className="preview-label">Your question</span>
            <p>{lastQuestion}</p>
            <span className="preview-note">
              The train assistant connection is not set up yet. This question is ready to be
              appended to its prompt.
            </span>
          </div>
        )}

        <p className="privacy-note">
          Check official operator updates before travelling.
        </p>
      </section>

      <footer className="footer">
        <span>Track · Your public transport companion</span>
        <span>Information can change — check before you travel</span>
      </footer>
    </main>
  )
}

export default App
