package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: sH0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7282sH0 {
    public final View a;
    public final C7700tx0 b;
    public C7032rH0 e;
    public C8900yk2 f;
    public InterfaceC5194jv2 g;
    public Rect l;
    public final C6033nH0 m;
    public InterfaceC0543Ff0 c = YG0.R;
    public InterfaceC0543Ff0 d = YG0.S;
    public C0669Gk2 h = new C0669Gk2(C4904il2.b, 4, "");
    public C2478Xv0 i = C2478Xv0.g;
    public final ArrayList j = new ArrayList();
    public final InterfaceC6021nE0 k = AbstractC3102bZ2.d(new C7450sx0(this, 5));

    public C7282sH0(View view, C6362ob c6362ob, C7700tx0 c7700tx0) {
        this.a = view;
        this.b = c7700tx0;
        this.m = new C6033nH0(c6362ob, c7700tx0);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JF1 a(EditorInfo editorInfo) {
        int i;
        int i2;
        int i3;
        int i4 = 5;
        C0669Gk2 c0669Gk2 = this.h;
        String str = c0669Gk2.a.N;
        C2478Xv0 c2478Xv0 = this.i;
        int i5 = c2478Xv0.e;
        boolean a = C2374Wv0.a(i5, 1);
        boolean z = c2478Xv0.a;
        if (!a) {
            if (C2374Wv0.a(i5, 0)) {
                i = 1;
            } else if (C2374Wv0.a(i5, 2)) {
                i = 2;
            } else if (C2374Wv0.a(i5, 6)) {
                i = 5;
            } else if (C2374Wv0.a(i5, 5)) {
                i = 7;
            } else if (C2374Wv0.a(i5, 3)) {
                i = 3;
            } else if (C2374Wv0.a(i5, 4)) {
                i = 4;
            } else {
                if (!C2374Wv0.a(i5, 7)) {
                    throw new IllegalStateException("invalid ImeAction".toString());
                }
                i = 6;
            }
            editorInfo.imeOptions = i;
            C9048zL0.a.a(editorInfo, c2478Xv0.f);
            i2 = c2478Xv0.d;
            if (!C6263oC0.a(i2, 1)) {
            }
            i3 = 1;
            editorInfo.inputType = i3;
            if (!z) {
            }
            if ((editorInfo.inputType & 1) == 1) {
            }
            int i6 = C4904il2.c;
            long j = c0669Gk2.b;
            editorInfo.initialSelStart = (int) (j >> 32);
            editorInfo.initialSelEnd = (int) (j & 4294967295L);
            VN2.b(editorInfo, str);
            editorInfo.imeOptions |= 33554432;
            if (AbstractC4112fb2.a) {
            }
            if (editorInfo.extras == null) {
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
            C6283oH0 c6283oH0 = AbstractC6533pH0.a;
            if (C4976j30.c()) {
            }
            JF1 jf1 = new JF1(this.h, new C2258Vs0(this, i4), this.i.c, this.e, this.f, this.g);
            this.j.add(new WeakReference(jf1));
            return jf1;
        }
        if (!z) {
            i = 0;
            editorInfo.imeOptions = i;
            C9048zL0.a.a(editorInfo, c2478Xv0.f);
            i2 = c2478Xv0.d;
            if (!C6263oC0.a(i2, 1)) {
                if (!C6263oC0.a(i2, 2)) {
                    if (C6263oC0.a(i2, 3)) {
                        i3 = 2;
                    } else if (C6263oC0.a(i2, 4)) {
                        i3 = 3;
                    } else if (C6263oC0.a(i2, 5)) {
                        i3 = 17;
                    } else if (C6263oC0.a(i2, 6)) {
                        i3 = 33;
                    } else if (C6263oC0.a(i2, 7)) {
                        i3 = 129;
                    } else if (C6263oC0.a(i2, 8)) {
                        i3 = 18;
                    } else {
                        if (!C6263oC0.a(i2, 9)) {
                            throw new IllegalStateException("Invalid Keyboard Type".toString());
                        }
                        i3 = 8194;
                    }
                    editorInfo.inputType = i3;
                    if (!z && (i3 & 1) == 1) {
                        editorInfo.inputType = i3 | 131072;
                        if (C2374Wv0.a(c2478Xv0.e, 1)) {
                            editorInfo.imeOptions |= 1073741824;
                        }
                    }
                    if ((editorInfo.inputType & 1) == 1) {
                        int i7 = c2478Xv0.b;
                        if (C5763mC0.a(i7, 1)) {
                            editorInfo.inputType |= 4096;
                        } else if (C5763mC0.a(i7, 2)) {
                            editorInfo.inputType |= 8192;
                        } else if (C5763mC0.a(i7, 3)) {
                            editorInfo.inputType |= 16384;
                        }
                        if (c2478Xv0.c) {
                            editorInfo.inputType |= 32768;
                        }
                    }
                    int i62 = C4904il2.c;
                    long j2 = c0669Gk2.b;
                    editorInfo.initialSelStart = (int) (j2 >> 32);
                    editorInfo.initialSelEnd = (int) (j2 & 4294967295L);
                    VN2.b(editorInfo, str);
                    editorInfo.imeOptions |= 33554432;
                    if (AbstractC4112fb2.a || C6263oC0.a(i2, 7) || C6263oC0.a(i2, 8)) {
                        if (editorInfo.extras == null) {
                            editorInfo.extras = new Bundle();
                        }
                        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
                    } else {
                        if (editorInfo.extras == null) {
                            editorInfo.extras = new Bundle();
                        }
                        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
                        D20.a.a(editorInfo);
                    }
                    C6283oH0 c6283oH02 = AbstractC6533pH0.a;
                    if (C4976j30.c()) {
                        C4976j30.a().i(editorInfo);
                    }
                    JF1 jf12 = new JF1(this.h, new C2258Vs0(this, i4), this.i.c, this.e, this.f, this.g);
                    this.j.add(new WeakReference(jf12));
                    return jf12;
                }
                editorInfo.imeOptions |= Integer.MIN_VALUE;
            }
            i3 = 1;
            editorInfo.inputType = i3;
            if (!z) {
                editorInfo.inputType = i3 | 131072;
                if (C2374Wv0.a(c2478Xv0.e, 1)) {
                }
            }
            if ((editorInfo.inputType & 1) == 1) {
            }
            int i622 = C4904il2.c;
            long j22 = c0669Gk2.b;
            editorInfo.initialSelStart = (int) (j22 >> 32);
            editorInfo.initialSelEnd = (int) (j22 & 4294967295L);
            VN2.b(editorInfo, str);
            editorInfo.imeOptions |= 33554432;
            if (AbstractC4112fb2.a) {
            }
            if (editorInfo.extras == null) {
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
            C6283oH0 c6283oH022 = AbstractC6533pH0.a;
            if (C4976j30.c()) {
            }
            JF1 jf122 = new JF1(this.h, new C2258Vs0(this, i4), this.i.c, this.e, this.f, this.g);
            this.j.add(new WeakReference(jf122));
            return jf122;
        }
        i = 6;
        editorInfo.imeOptions = i;
        C9048zL0.a.a(editorInfo, c2478Xv0.f);
        i2 = c2478Xv0.d;
        if (!C6263oC0.a(i2, 1)) {
        }
        i3 = 1;
        editorInfo.inputType = i3;
        if (!z) {
        }
        if ((editorInfo.inputType & 1) == 1) {
        }
        int i6222 = C4904il2.c;
        long j222 = c0669Gk2.b;
        editorInfo.initialSelStart = (int) (j222 >> 32);
        editorInfo.initialSelEnd = (int) (j222 & 4294967295L);
        VN2.b(editorInfo, str);
        editorInfo.imeOptions |= 33554432;
        if (AbstractC4112fb2.a) {
        }
        if (editorInfo.extras == null) {
        }
        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
        C6283oH0 c6283oH0222 = AbstractC6533pH0.a;
        if (C4976j30.c()) {
        }
        JF1 jf1222 = new JF1(this.h, new C2258Vs0(this, i4), this.i.c, this.e, this.f, this.g);
        this.j.add(new WeakReference(jf1222));
        return jf1222;
    }
}
