package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import java.util.Objects;

/* renamed from: mx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C5951mx0 {
    public final InputConfiguration a;

    public C5951mx0(Object obj) {
        this.a = (InputConfiguration) obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5951mx0)) {
            return false;
        }
        return Objects.equals(this.a, ((C5951mx0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
