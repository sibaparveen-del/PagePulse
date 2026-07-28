package com.pagepulse.service;
import com.pagepulse.model.AuditResponse;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.stereotype.Service;

@Service
public class AuditService{

	public AuditResponse auditWebsite(String url) {
		try {
			long startTime = System.currentTimeMillis();
			Connection.Response response = Jsoup.connect(url).timeout(5000).execute();
			Document document = response.parse();
			long endTime = System.currentTimeMillis();
			long responseTime = endTime - startTime;
			int status = response.statusCode();
			String title = document.title();
			Element metaTag = document.selectFirst("meta[name=description]");
			String metaDescription = "";
			
			if(metaTag != null){
				metaDescription = metaTag.attr("content");
			}
			
			int h1Count = document.select("hi").size();
			String text = document.body().text();
			
			int wordCount = text.split("\\s+").length;
			
			return new AuditResponse(status,responseTime,title,metaDescription,h1Count,wordCount,url);
		}catch (Exception e) {
		    AuditResponse response = new AuditResponse();
		    response.setStatus(500);
		    response.setUrl(url);
		    response.setTitle("Unable to reach website");
		    response.setMetaDescription("");
		    response.setWordCount(0);
		    response.setH1Count(0);
		    return response;
		}
	}

	
}
