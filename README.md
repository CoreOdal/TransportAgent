# TransportAgent | [![Presubmit](https://github.com/CoreOdal/TransportAgent/actions/workflows/presubmit.yml/badge.svg)](https://github.com/CoreOdal/TransportAgent/actions/workflows/presubmit.yml)

TransportAgent is an early-stage Java prototype that uses Google's Gemini API to retrieve and summarise public transport information.

## What it currently does

- Calls the Gemini 3.5 Flash Lite model with a prompt about active transport disruptions.
- Registers `NtaApi.fetchAlerts()` as a tool that Gemini can request.
- Fetches the latest National Transport Authority (NTA) GTFS-Realtime alerts API response.
- Sends the API response back to Gemini and prints a plain-text summary.
- Limits Gemini to five tool calls per run.

The project currently uses Java 21 and Maven. Its entry point is `GeminiApi.java`, and the NTA API integration is in `Integrations/NtaApi.java`.

## Run locally

Set the required API credentials:

```powershell
$env:NTA_API_KEY="your-nta-api-key"
$env:GOOGLE_API_KEY="your-google-ai-api-key"
```

Then run:

```powershell
mvn compile exec:java
```

## Goal

The goal is to turn TransportAgent into a fully working transport assistant with:

- A React web interface.
- Firebase Authentication for user accounts and login.
- Firestore for persistence, or PostgreSQL as another possible database option.
- Multiple specialised agents for tasks such as alerts, route planning, journey updates, and transport data integration.
- Stored user preferences, saved journeys, chat history, and agent results.
- A web application suitable for regular use by commuters.
