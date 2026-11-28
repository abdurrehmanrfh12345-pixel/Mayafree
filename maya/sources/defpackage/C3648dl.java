package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: dl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3648dl implements InterfaceC6481p40 {
    public final int a;
    public final int b;
    public final List c;
    public final List d;

    public C3648dl(int i, int i2, List list, List list2) {
        this.a = i;
        this.b = i2;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.d = list2;
    }

    public static C3648dl e(int i, int i2, ArrayList arrayList, List list) {
        return new C3648dl(i, i2, Collections.unmodifiableList(new ArrayList(list)), Collections.unmodifiableList(new ArrayList(arrayList)));
    }

    @Override // defpackage.InterfaceC6481p40
    public final int a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6481p40
    public final List b() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6481p40
    public final List c() {
        return this.d;
    }

    @Override // defpackage.InterfaceC6481p40
    public final int d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3648dl)) {
            return false;
        }
        C3648dl c3648dl = (C3648dl) obj;
        return this.a == c3648dl.a && this.b == c3648dl.b && this.c.equals(c3648dl.c) && this.d.equals(c3648dl.d);
    }

    public final int hashCode() {
        return ((((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableEncoderProfilesProxy{defaultDurationSeconds=");
        sb.append(this.a);
        sb.append(", recommendedFileFormat=");
        sb.append(this.b);
        sb.append(", audioProfiles=");
        sb.append(this.c);
        sb.append(", videoProfiles=");
        return AbstractC5894mj.o(sb, this.d, "}");
    }
}
