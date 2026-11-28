package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* renamed from: Zu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2682Zu0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1438Nv0 R;
    public final /* synthetic */ C4242g71 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2682Zu0(C1438Nv0 c1438Nv0, C4242g71 c4242g71, CS cs) {
        super(2, cs);
        this.R = c1438Nv0;
        this.S = c4242g71;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2682Zu0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2682Zu0(this.R, this.S, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        r0 = r0.toByteArray();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        if (r0.length != 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        if ((!r6) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004d, code lost:
    
        defpackage.PZ2.s(r10, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return r0;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        LX2.c(obj);
        C4242g71 c4242g71 = this.S;
        C1438Nv0 c1438Nv0 = this.R;
        c1438Nv0.getClass();
        try {
            InputStream openInputStream = c1438Nv0.a.getContentResolver().openInputStream(c4242g71.b);
            if (openInputStream == null) {
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[65536];
                long j = 0;
                while (true) {
                    int read = openInputStream.read(bArr);
                    boolean z = false;
                    if (read < 0) {
                        break;
                    }
                    j += read;
                    if (j > 41943040) {
                        PZ2.s(openInputStream, null);
                        return null;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
