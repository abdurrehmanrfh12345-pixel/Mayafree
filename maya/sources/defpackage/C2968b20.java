package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;

/* renamed from: b20, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2968b20 implements Z10 {
    public static final C4804iM1 a = new C4804iM1(new Object(), 24);
    public static final Set b = Collections.singleton(V10.d);

    @Override // defpackage.Z10
    public final Set a() {
        return b;
    }

    @Override // defpackage.Z10
    public final Set b(V10 v10) {
        AbstractC9082zT2.d("DynamicRange is not supported: " + v10, V10.d.equals(v10));
        return b;
    }

    @Override // defpackage.Z10
    public final DynamicRangeProfiles c() {
        return null;
    }
}
