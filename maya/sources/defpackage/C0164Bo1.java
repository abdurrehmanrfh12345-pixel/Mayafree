package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* renamed from: Bo1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0164Bo1 {
    public final Object a;

    public C0164Bo1(Object obj) {
        this.a = obj;
    }

    public final void a(Surface surface) {
        ((OutputConfiguration) c()).addSurface(surface);
    }

    public final void b() {
        ((OutputConfiguration) c()).enableSurfaceSharing();
    }

    public Object c() {
        Object obj = this.a;
        AbstractC9082zT2.e(obj instanceof C0060Ao1);
        return ((C0060Ao1) obj).a;
    }

    public String d() {
        return ((C0060Ao1) this.a).b;
    }

    public final Surface e() {
        return ((OutputConfiguration) c()).getSurface();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0164Bo1)) {
            return false;
        }
        return Objects.equals(this.a, ((C0164Bo1) obj).a);
    }

    public void f(long j) {
        ((C0060Ao1) this.a).c = j;
    }

    public void g(String str) {
        ((C0060Ao1) this.a).b = str;
    }

    public void h(long j) {
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
