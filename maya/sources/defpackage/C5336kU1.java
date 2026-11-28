package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* renamed from: kU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5336kU1 implements InterfaceC5586lU1 {
    public final List a;
    public final CameraCaptureSession.StateCallback b;
    public final Executor c;
    public C6451ox0 e = null;
    public final int d = 0;

    public C5336kU1(ArrayList arrayList, Executor executor, C6450ox c6450ox) {
        this.a = Collections.unmodifiableList(new ArrayList(arrayList));
        this.b = c6450ox;
        this.c = executor;
    }

    @Override // defpackage.InterfaceC5586lU1
    public final Object a() {
        return null;
    }

    @Override // defpackage.InterfaceC5586lU1
    public final int b() {
        return this.d;
    }

    @Override // defpackage.InterfaceC5586lU1
    public final CameraCaptureSession.StateCallback c() {
        return this.b;
    }

    @Override // defpackage.InterfaceC5586lU1
    public final List d() {
        return this.a;
    }

    @Override // defpackage.InterfaceC5586lU1
    public final C6451ox0 e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5336kU1) {
            C5336kU1 c5336kU1 = (C5336kU1) obj;
            if (Objects.equals(this.e, c5336kU1.e) && this.d == c5336kU1.d) {
                List list = this.a;
                int size = list.size();
                List list2 = c5336kU1.a;
                if (size == list2.size()) {
                    for (int i = 0; i < list.size(); i++) {
                        if (!((C9165zo1) list.get(i)).equals(list2.get(i))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC5586lU1
    public final Executor f() {
        return this.c;
    }

    @Override // defpackage.InterfaceC5586lU1
    public final void g(CaptureRequest captureRequest) {
    }

    @Override // defpackage.InterfaceC5586lU1
    public final void h(C6451ox0 c6451ox0) {
        if (this.d == 1) {
            throw new UnsupportedOperationException("Method not supported for high speed session types");
        }
        this.e = c6451ox0;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() ^ 31;
        int i = (hashCode << 5) - hashCode;
        C6451ox0 c6451ox0 = this.e;
        int hashCode2 = (c6451ox0 == null ? 0 : c6451ox0.a.hashCode()) ^ i;
        return this.d ^ ((hashCode2 << 5) - hashCode2);
    }
}
