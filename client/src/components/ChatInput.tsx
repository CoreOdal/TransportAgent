import { useState, type FormEvent } from 'react'

type ChatInputProps = {
  onSubmit: (question: string) => void
}

function ChatInput({ onSubmit }: ChatInputProps) {
  const [question, setQuestion] = useState('')

  function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault()
    const trimmedQuestion = question.trim()

    if (!trimmedQuestion) {
      return
    }

    onSubmit(trimmedQuestion)
    setQuestion('')
  }

  return (
    <form className="chat-input" onSubmit={handleSubmit}>
      <label className="visually-hidden" htmlFor="question">
        Ask the train assistant a question
      </label>
      <textarea
        id="question"
        name="question"
        placeholder="Ask anything about your train journey..."
        rows={2}
        value={question}
        onChange={(event) => setQuestion(event.target.value)}
      />
      <div className="input-footer">
        <span className="input-hint">Ready to append to the assistant prompt</span>
        <button type="submit" disabled={!question.trim()}>
          <span>Ask</span>
          <svg viewBox="0 0 20 20" fill="none" aria-hidden="true">
            <path d="M4.25 10h11.5m-5-5 5 5-5 5" />
          </svg>
        </button>
      </div>
    </form>
  )
}

export default ChatInput
