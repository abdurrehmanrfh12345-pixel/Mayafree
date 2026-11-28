package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: vA0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8004vA0 implements InterfaceC6187nt2 {
    public static final SimpleDateFormat a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // defpackage.U30
    public final void a(Object obj, Object obj2) {
        ((InterfaceC6437ot2) obj2).b(a.format((Date) obj));
    }
}
