package defpackage;

import android.hardware.camera2.params.OutputConfiguration;

/* renamed from: Do1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0372Do1 extends C0164Bo1 {
    @Override // defpackage.C0164Bo1
    public Object c() {
        Object obj = this.a;
        AbstractC9082zT2.e(obj instanceof C0268Co1);
        return ((C0268Co1) obj).a;
    }

    @Override // defpackage.C0164Bo1
    public final String d() {
        return null;
    }

    @Override // defpackage.C0164Bo1
    public void f(long j) {
        ((C0268Co1) this.a).b = j;
    }

    @Override // defpackage.C0164Bo1
    public final void g(String str) {
        ((OutputConfiguration) c()).setPhysicalCameraId(str);
    }
}
