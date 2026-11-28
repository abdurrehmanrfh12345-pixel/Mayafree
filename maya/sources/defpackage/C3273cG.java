package defpackage;

import android.util.LruCache;

/* renamed from: cG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3273cG extends LruCache {
    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        C4109fb c4109fb = ((C3023bG) obj2).a;
        return c4109fb.a.getHeight() * c4109fb.a.getWidth() * 4;
    }
}
