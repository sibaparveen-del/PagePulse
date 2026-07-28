# 🚀 PagePulse

PagePulse is a Website SEO Audit Tool built using Spring Boot.

## Features

- Checks HTTP Status Code
- Measures Response Time
- Fetches Page Title
- Extracts Meta Description
- Counts H1 Tags
- Counts Approximate Words
- Handles Invalid URLs gracefully

## Tech Stack

- Java 17
- Spring Boot
- Maven
- Jsoup
- HTML
- CSS
- JavaScript

## API

GET

/api/audit?url=https://example.com

Example Response

```json
{
  "status":200,
  "responseTime":850,
  "title":"Example Domain",
  "metaDescription":"",
  "wordCount":19,
  "h1Count":0,
  "url":"https://example.com"
}
```

## Tests

JUnit tests cover

- Valid URL
- Invalid URL
- Empty URL

## Future Improvements

- SEO Score
- Mobile Friendliness
- Lighthouse Integration
- Export PDF Report

Built for Digital Heroes Internship Task.