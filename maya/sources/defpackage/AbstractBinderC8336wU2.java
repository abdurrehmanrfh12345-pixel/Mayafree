package defpackage;

import java.lang.ref.WeakReference;

/* renamed from: wU2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC8336wU2 extends AbstractBinderC3825eS2 {
    public static final WeakReference d = new WeakReference(null);
    public WeakReference c;

    @Override // defpackage.AbstractBinderC3825eS2
    public final byte[] i() {
        byte[] bArr;
        synchronized (this) {
            try {
                bArr = (byte[]) this.c.get();
                if (bArr == null) {
                    bArr = j();
                    this.c = new WeakReference(bArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArr;
    }

    public abstract byte[] j();
}
