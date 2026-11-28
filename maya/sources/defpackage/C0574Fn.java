package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.util.Size;
import java.util.List;

/* renamed from: Fn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0574Fn implements InterfaceC1478Of0 {
    public final /* synthetic */ int a;

    public /* synthetic */ C0574Fn(int i) {
        this.a = i;
    }

    @Override // defpackage.InterfaceC1478Of0
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                C3898el c3898el = (C3898el) obj;
                if (c3898el == null) {
                    return null;
                }
                C2229Vl d = C2333Wl.d();
                String str = c3898el.b;
                if (str == null) {
                    throw new NullPointerException("Null mimeType");
                }
                d.a = str;
                d.b = Integer.valueOf(c3898el.g);
                d.d = new Size(c3898el.e, c3898el.f);
                d.g = Integer.valueOf(c3898el.d);
                d.i = Integer.valueOf(c3898el.c);
                d.c = 1;
                C2333Wl a = d.a();
                try {
                    MediaCodec b = new C8655xm(2).b(a.b());
                    MediaCodecInfo codecInfo = b.getCodecInfo();
                    b.release();
                    C1021Ju2 c1021Ju2 = new C1021Ju2(codecInfo, a.a);
                    int i = a.i;
                    int intValue = c1021Ju2.O.getBitrateRange().clamp(Integer.valueOf(i)).intValue();
                    return intValue == i ? c3898el : new C3898el(c3898el.a, c3898el.b, intValue, c3898el.d, c3898el.e, c3898el.f, c3898el.g, c3898el.h, c3898el.i, c3898el.j);
                } catch (C8458wz0 unused) {
                    return null;
                }
            case 1:
                return Boolean.TRUE;
            case 2:
                return Boolean.valueOf(((List) obj).contains(Boolean.TRUE));
            case 3:
                int i2 = C1649Pw.f;
                return Boolean.FALSE;
            case 4:
                C2929at0 c2929at0 = C3680dt0.v;
                return null;
            default:
                C2333Wl c2333Wl = (C2333Wl) obj;
                try {
                    MediaCodec b2 = new C8655xm(2).b(c2333Wl.b());
                    MediaCodecInfo codecInfo2 = b2.getCodecInfo();
                    b2.release();
                    return new C1021Ju2(codecInfo2, c2333Wl.a);
                } catch (C8458wz0 unused2) {
                    return null;
                }
        }
    }
}
