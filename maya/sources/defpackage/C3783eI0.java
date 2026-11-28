package defpackage;

import java.io.File;

/* renamed from: eI0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3783eI0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C4536hI0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3783eI0(C4536hI0 c4536hI0, int i) {
        super(0);
        this.O = i;
        this.P = c4536hI0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        boolean z;
        switch (this.O) {
            case 0:
                return new File(this.P.a.getFilesDir(), "tool_bundle.json");
            default:
                C4536hI0 c4536hI0 = this.P;
                c4536hI0.getClass();
                int[] iArr = C0723Gy0.a;
                if (!C0723Gy0.c) {
                    switch (((EnumC4787iI0) c4536hI0.f.getValue()).ordinal()) {
                        case 0:
                        case 2:
                        case 4:
                            z = true;
                            break;
                        case 1:
                        case 3:
                        case 5:
                        case 6:
                            break;
                        default:
                            throw new RuntimeException();
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
        }
    }
}
