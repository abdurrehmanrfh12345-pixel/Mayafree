package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: kz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5458kz {
    public static final C2641Zk i = new C2641Zk(null, "camerax.core.captureConfig.rotation", Integer.TYPE);
    public static final C2641Zk j = new C2641Zk(null, "camerax.core.captureConfig.jpegQuality", Integer.class);
    public static final C2641Zk k = new C2641Zk(null, "camerax.core.captureConfig.resolvedFrameRate", Range.class);
    public final List a;
    public final InterfaceC5814mP b;
    public final int c;
    public final Range d;
    public final List e;
    public final boolean f;
    public final C8380wf2 g;
    public final InterfaceC4197fx h;

    public C5458kz(ArrayList arrayList, C7411sn1 c7411sn1, int i2, Range range, ArrayList arrayList2, boolean z, C8380wf2 c8380wf2, InterfaceC4197fx interfaceC4197fx) {
        this.a = arrayList;
        this.b = c7411sn1;
        this.c = i2;
        this.d = range;
        this.e = Collections.unmodifiableList(arrayList2);
        this.f = z;
        this.g = c8380wf2;
        this.h = interfaceC4197fx;
    }
}
