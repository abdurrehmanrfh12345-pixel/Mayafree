package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.media.ImageWriter;

/* renamed from: hH2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4534hH2 {
    public final C7199rx a;
    public final C5034jH2 b;
    public boolean c = false;
    public boolean d = false;
    public final boolean e;
    public final boolean f;
    public NM1 g;
    public C91 h;
    public C5447kw0 i;
    public ImageWriter j;

    /* JADX WARN: Type inference failed for: r0v2, types: [Sw, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [jH2, li] */
    public C4534hH2(C7199rx c7199rx) {
        boolean z;
        this.e = false;
        this.f = false;
        this.a = c7199rx;
        int[] iArr = (int[]) c7199rx.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i : iArr) {
                if (i == 4) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        this.e = z;
        this.f = MX.a.b(C4785iH2.class) != null;
        this.b = new C5640li(3, (C1961Sw) new Object());
    }
}
