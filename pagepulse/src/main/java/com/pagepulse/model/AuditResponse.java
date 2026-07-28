package com.pagepulse.model;

public class AuditResponse {

	private int status;
	private long responseTime;
	private String title;
	private String metaDescription;
	private int h1Count;
	private int wordCount;
	private String url;
	
	public AuditResponse() {
		
	}

	public AuditResponse(int status, long responseTime, String title, String metaDescription, int h1Count,
			int wordCount, String url) {
		super();
		this.status = status;
		this.responseTime = responseTime;
		this.title = title;
		this.metaDescription = metaDescription;
		this.h1Count = h1Count;
		this.wordCount = wordCount;
		this.url = url;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public long getResponseTime() {
		return responseTime;
	}

	public void setResponseTime(long responseTime) {
		this.responseTime = responseTime;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getMetaDescription() {
		return metaDescription;
	}

	public void setMetaDescription(String metaDescription) {
		this.metaDescription = metaDescription;
	}

	public int getH1Count() {
		return h1Count;
	}

	public void setH1Count(int h1Count) {
		this.h1Count = h1Count;
	}

	public int getWordCount() {
		return wordCount;
	}

	public void setWordCount(int wordCount) {
		this.wordCount = wordCount;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}
	
	
	
	
	
}
