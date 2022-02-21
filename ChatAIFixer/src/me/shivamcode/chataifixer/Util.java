package me.shivamcode.chataifixer;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.ParseException;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

public class Util {
	public static String apiKey = "";
	private static SettingsManager sm = SettingsManager.getInstance();
	private static final CloseableHttpClient httpClient = HttpClients.createDefault();

	@SuppressWarnings("unused")
	public static String fix(String s) throws ParseException, IOException, URISyntaxException {

		HttpGet request = new HttpGet("http://localhost:3000/api/openai_messagefixer");

		URI uri = new URIBuilder(request.getURI()).addParameter("context", "[]").addParameter("prompt", s)
				.addParameter("key", apiKey).build();
		((HttpRequestBase) request).setURI(uri);

		try (CloseableHttpResponse response = httpClient.execute(request)) {

			// Get HttpResponse Status
			System.out.println(response.getStatusLine().toString());

			HttpEntity entity = response.getEntity();
			Header headers = entity.getContentType();
			System.out.println(headers);

			if (entity != null) {
				// return it as a String
				String result = EntityUtils.toString(entity);
				System.out.println(result);
				return result.trim();
			}

		}
		return s + "error";
	}
}
