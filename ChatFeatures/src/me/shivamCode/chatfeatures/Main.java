package me.shivamCode.chatfeatures;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.json.JSONObject;

public class Main extends JavaPlugin implements Listener {

	public void onEnable() {
		Bukkit.getServer().getPluginManager().registerEvents(this, this);
	}

	@EventHandler
	public void on(AsyncPlayerChatEvent e) {
		CloseableHttpClient httpclient = HttpClients.createDefault();
		try {
			List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();
			nameValuePairs.add(new BasicNameValuePair("text", e.getMessage()));
			HttpGet httpGet = new HttpGet("http://localhost:42423/classify");
			URI uri = new URIBuilder(httpGet.getURI()).addParameters(nameValuePairs).build();
			((HttpRequestBase) httpGet).setURI(uri);

			System.out.println("Executing request " + httpGet.getRequestLine());

			// Create a custom response handler
			ResponseHandler<String> responseHandler = new ResponseHandler<String>() {

				@Override
				public String handleResponse(final HttpResponse response) throws ClientProtocolException, IOException {
					int status = response.getStatusLine().getStatusCode();
					if (status >= 200 && status < 300) {
						HttpEntity entity = response.getEntity();
						return entity != null ? EntityUtils.toString(entity) : null;
					} else {
						throw new ClientProtocolException("Unexpected response status: " + status);
					}
				}

			};
			String responseBody = httpclient.execute(httpGet, responseHandler);

			var obj = new JSONObject(responseBody);
			try {
				obj.get("error");
				return;
			} catch (Exception e1) {

			}
			boolean safe = obj.getBoolean("safe");
			if (!safe) {
				String reason = obj.getString("reason");
				e.setCancelled(true);
				e.getPlayer().sendMessage("Your message could not be sent because it was flagged: " + reason);
				getLogger().warning("User " + e.getPlayer().getName() + " sent unsafe chat message: " + reason);
				getLogger().info("\"" + e.getMessage() + "\"");
				getLogger().info(obj.toString(2));
			}
			System.out.println("----------------------------------------");
			System.out.println(responseBody);
		} catch (ClientProtocolException e1) {
			e.getPlayer().sendMessage("§cError: " + e1.toString());
			e1.printStackTrace();
		} catch (IOException e1) {
			e.getPlayer().sendMessage("§cError: " + e1.toString());
			e1.printStackTrace();
		} catch (URISyntaxException e1) {
			e.getPlayer().sendMessage("§cError: " + e1.toString());
			e1.printStackTrace();
		} finally {
			try {
				httpclient.close();
			} catch (IOException e1) {
				e.getPlayer().sendMessage("§cError: " + e1.toString());
				e1.printStackTrace();
			}
		}
	}

}
