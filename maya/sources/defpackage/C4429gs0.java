package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: gs0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4429gs0 extends LinkedHashMap {
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof C2925as0) {
            return super.containsKey((C2925as0) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof float[]) {
            return super.containsValue((float[]) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof C2925as0) {
            return (float[]) super.get((C2925as0) obj);
        }
        return null;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof C2925as0) ? obj2 : (float[]) super.getOrDefault((C2925as0) obj, (float[]) obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof C2925as0) {
            return (float[]) super.remove((C2925as0) obj);
        }
        return null;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        return super.size() > 16;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof C2925as0) && (obj2 instanceof float[])) {
            return super.remove((C2925as0) obj, (float[]) obj2);
        }
        return false;
    }
}
