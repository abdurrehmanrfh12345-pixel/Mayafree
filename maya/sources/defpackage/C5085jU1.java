package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* renamed from: jU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5085jU1 implements InterfaceC5586lU1 {
    public final SessionConfiguration a;
    public final List b;

    public C5085jU1(ArrayList arrayList, Executor executor, C6450ox c6450ox) {
        C9165zo1 c9165zo1;
        SessionConfiguration sessionConfiguration = new SessionConfiguration(0, C5836mU1.a(arrayList), executor, c6450ox);
        this.a = sessionConfiguration;
        List<OutputConfiguration> outputConfigurations = sessionConfiguration.getOutputConfigurations();
        ArrayList arrayList2 = new ArrayList(outputConfigurations.size());
        for (OutputConfiguration outputConfiguration : outputConfigurations) {
            if (outputConfiguration == null) {
                c9165zo1 = null;
            } else {
                int i = Build.VERSION.SDK_INT;
                c9165zo1 = new C9165zo1(i >= 33 ? new C0164Bo1(outputConfiguration) : i >= 28 ? new C0164Bo1(new C0268Co1(outputConfiguration)) : new C0164Bo1(new C0060Ao1(outputConfiguration)));
            }
            arrayList2.add(c9165zo1);
        }
        this.b = Collections.unmodifiableList(arrayList2);
    }

    @Override // defpackage.InterfaceC5586lU1
    public final Object a() {
        return this.a;
    }

    @Override // defpackage.InterfaceC5586lU1
    public final int b() {
        return this.a.getSessionType();
    }

    @Override // defpackage.InterfaceC5586lU1
    public final CameraCaptureSession.StateCallback c() {
        return this.a.getStateCallback();
    }

    @Override // defpackage.InterfaceC5586lU1
    public final List d() {
        return this.b;
    }

    @Override // defpackage.InterfaceC5586lU1
    public final C6451ox0 e() {
        return C6451ox0.a(this.a.getInputConfiguration());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5085jU1) {
            return Objects.equals(this.a, ((C5085jU1) obj).a);
        }
        return false;
    }

    @Override // defpackage.InterfaceC5586lU1
    public final Executor f() {
        return this.a.getExecutor();
    }

    @Override // defpackage.InterfaceC5586lU1
    public final void g(CaptureRequest captureRequest) {
        this.a.setSessionParameters(captureRequest);
    }

    @Override // defpackage.InterfaceC5586lU1
    public final void h(C6451ox0 c6451ox0) {
        this.a.setInputConfiguration(c6451ox0.a.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
