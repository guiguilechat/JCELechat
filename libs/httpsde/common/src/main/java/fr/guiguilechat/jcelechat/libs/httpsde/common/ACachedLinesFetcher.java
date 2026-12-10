package fr.guiguilechat.jcelechat.libs.httpsde.common;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Request.Builder;
import okhttp3.Response;

/// fetch an url for lines and convert them to a class.
@RequiredArgsConstructor
public abstract class ACachedLinesFetcher <T>{

	// class to construct
	private final Class<? extends T> clazz;

	protected abstract String fetchURL();

	public void postCreate(T created) {
	}


	private final static long TIMEOUT_S = 12;
	
	@Getter(lazy = true)
	@Accessors(fluent = true)
	private static final OkHttpClient client =
			new OkHttpClient.Builder()
					.cache(new Cache(new File("./.cache"), 1024 * 1024 * 1024))// 1GB
					.callTimeout(TIMEOUT_S, TimeUnit.SECONDS)
					.connectTimeout(TIMEOUT_S, TimeUnit.SECONDS)
					.readTimeout(TIMEOUT_S, TimeUnit.SECONDS)
					.writeTimeout(TIMEOUT_S, TimeUnit.SECONDS)
					.build();

	private List<T> fetched = null;
	
	protected boolean needFetch() {
		// TODO check time etc. to refresh
		return fetched==null;
	}
	
	private final Object fetchSync = new Object();

	public List<T> all() {
		if(needFetch()) {
			synchronized (fetchSync) {
				if(needFetch()) {
					fetchData();
				}
			}
		}
		return fetched;
	}
	
	@Getter(lazy=true)
	@Accessors(fluent = true)
	private final ObjectReader reader = new ObjectMapper().reader();
	
	/// fetch a new list of T from the {@link #fetchURL()}, process them, and store them in {@link #fetched} 
	/// @throws IOException 
	protected void fetchData() {
		OkHttpClient cl = client();
		Builder rb =
				new Request.Builder()
						.url(fetchURL());
		try(Response r = cl.newCall(rb.build()).execute()){
			List<T> newData = r.body().string().lines().map(this::convert).toList();
			processNewData(newData);
			fetched=newData;
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
	
	protected void processNewData(List<T> newData) {
		
	}

	protected T convert(String line) {
		try {
			T ret = reader().readValue(line, clazz);
			postCreate(ret);
			return ret;
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

}
