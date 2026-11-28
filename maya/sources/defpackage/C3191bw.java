package defpackage;

import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* renamed from: bw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3191bw implements InterfaceC4768iD1 {
    public final C1476Oe2 a;
    public List b = null;

    public C3191bw(C7199rx c7199rx) {
        this.a = c7199rx.b();
    }

    public final ArrayList c() {
        if (this.b == null) {
            Size[] q = this.a.q(34);
            List asList = q != null ? Arrays.asList((Size[]) q.clone()) : Collections.emptyList();
            this.b = asList;
            Objects.toString(asList);
        }
        return new ArrayList(this.b);
    }
}
