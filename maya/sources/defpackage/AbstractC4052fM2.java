package defpackage;

import java.util.AbstractSet;
import java.util.Collection;

/* renamed from: fM2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4052fM2 extends AbstractSet {
    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        return AbstractC4088fV2.i(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        collection.getClass();
        return super.retainAll(collection);
    }
}
