package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: a20, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2717a20 implements Z10 {
    public final DynamicRangeProfiles a;

    public C2717a20(Object obj) {
        this.a = (DynamicRangeProfiles) obj;
    }

    public static Set d(Set set) {
        if (set.isEmpty()) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            long longValue = ((Long) it.next()).longValue();
            V10 b = W10.b(longValue);
            AbstractC9082zT2.g(b, "Dynamic range profile cannot be converted to a DynamicRange object: " + longValue);
            hashSet.add(b);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // defpackage.Z10
    public final Set a() {
        return d(this.a.getSupportedProfiles());
    }

    @Override // defpackage.Z10
    public final Set b(V10 v10) {
        Long a = W10.a(v10, this.a);
        AbstractC9082zT2.d("DynamicRange is not supported: " + v10, a != null);
        return d(this.a.getProfileCaptureRequestConstraints(a.longValue()));
    }

    @Override // defpackage.Z10
    public final DynamicRangeProfiles c() {
        return this.a;
    }
}
