package fr.guiguilechat.jcelechat.libs.httpsde.common.caches;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;

public abstract class IntegerIndexCache<T> extends ACachedLinesFetcher<T> {

	public IntegerIndexCache(Class<? extends T> clazz) {
		super(clazz);
	}

	private Map<Integer, T> byId = null;

	private Object byIdLock = new Object();

	public T byId(int id) {
		if (byId == null) {
			synchronized (byIdLock) {
				if (byId == null) {
					fetchData();
				}
			}
		}
		return byId.get(id);
	}

	protected abstract int extractId(T object);

	@Override
	protected void processNewData(List<T> newData) {
		byId = newData.stream().collect(Collectors.toMap(this::extractId, o -> o));
	}

}
