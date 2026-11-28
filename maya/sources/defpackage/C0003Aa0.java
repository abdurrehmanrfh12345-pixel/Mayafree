package defpackage;

import java.io.File;
import java.util.ArrayDeque;

/* renamed from: Aa0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0003Aa0 extends AbstractC2706a0 {
    public final ArrayDeque P;
    public final /* synthetic */ C0211Ca0 Q;

    public C0003Aa0(C0211Ca0 c0211Ca0) {
        this.Q = c0211Ca0;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.P = arrayDeque;
        boolean isDirectory = c0211Ca0.a.isDirectory();
        File file = c0211Ca0.a;
        if (isDirectory) {
            arrayDeque.push(b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new AbstractC0107Ba0(file));
        } else {
            this.N = 3;
        }
    }

    @Override // defpackage.AbstractC2706a0
    public final void a() {
        File file;
        File a;
        while (true) {
            ArrayDeque arrayDeque = this.P;
            AbstractC0107Ba0 abstractC0107Ba0 = (AbstractC0107Ba0) arrayDeque.peek();
            if (abstractC0107Ba0 == null) {
                file = null;
                break;
            }
            a = abstractC0107Ba0.a();
            if (a == null) {
                arrayDeque.pop();
            } else if (a.equals(abstractC0107Ba0.a) || !a.isDirectory() || arrayDeque.size() >= this.Q.f) {
                break;
            } else {
                arrayDeque.push(b(a));
            }
        }
        file = a;
        if (file == null) {
            this.N = 3;
        } else {
            this.O = file;
            this.N = 1;
        }
    }

    public final AbstractC8358wa0 b(File file) {
        int C = AbstractC8195vw.C(this.Q.b);
        if (C == 0) {
            return new C9108za0(this, file);
        }
        if (C == 1) {
            return new C8608xa0(this, file);
        }
        throw new RuntimeException();
    }
}
