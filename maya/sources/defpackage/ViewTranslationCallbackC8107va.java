package defpackage;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* renamed from: va, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTranslationCallbackC8107va implements ViewTranslationCallback {
    public static final ViewTranslationCallbackC8107va a = new Object();

    public final boolean onClearTranslation(View view) {
        InterfaceC0439Ef0 interfaceC0439Ef0;
        ViewOnAttachStateChangeListenerC0522Fa contentCaptureManager$ui_release = ((C4105fa) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.T = 1;
        C6622pd1 b = contentCaptureManager$ui_release.b();
        Object[] objArr = b.c;
        long[] jArr = b.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            C6332oT1 c6332oT1 = ((C8081vT1) objArr[(i << 3) + i3]).a.d;
                            if (AbstractC2851aZ2.b(c6332oT1, C8581xT1.w) != null) {
                                Object obj = c6332oT1.N.get(AbstractC6082nT1.l);
                                if (obj == null) {
                                    obj = null;
                                }
                                I0 i0 = (I0) obj;
                                if (i0 != null && (interfaceC0439Ef0 = (InterfaceC0439Ef0) i0.b) != null) {
                                }
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return true;
    }

    public final boolean onHideTranslation(View view) {
        InterfaceC0543Ff0 interfaceC0543Ff0;
        ViewOnAttachStateChangeListenerC0522Fa contentCaptureManager$ui_release = ((C4105fa) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.T = 1;
        C6622pd1 b = contentCaptureManager$ui_release.b();
        Object[] objArr = b.c;
        long[] jArr = b.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            C6332oT1 c6332oT1 = ((C8081vT1) objArr[(i << 3) + i3]).a.d;
                            if (TX2.b(AbstractC2851aZ2.b(c6332oT1, C8581xT1.w), Boolean.TRUE)) {
                                Object obj = c6332oT1.N.get(AbstractC6082nT1.k);
                                if (obj == null) {
                                    obj = null;
                                }
                                I0 i0 = (I0) obj;
                                if (i0 != null && (interfaceC0543Ff0 = (InterfaceC0543Ff0) i0.b) != null) {
                                }
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return true;
    }

    public final boolean onShowTranslation(View view) {
        InterfaceC0543Ff0 interfaceC0543Ff0;
        ViewOnAttachStateChangeListenerC0522Fa contentCaptureManager$ui_release = ((C4105fa) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.T = 2;
        C6622pd1 b = contentCaptureManager$ui_release.b();
        Object[] objArr = b.c;
        long[] jArr = b.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        C6332oT1 c6332oT1 = ((C8081vT1) objArr[(i << 3) + i3]).a.d;
                        if (TX2.b(AbstractC2851aZ2.b(c6332oT1, C8581xT1.w), Boolean.FALSE)) {
                            Object obj = c6332oT1.N.get(AbstractC6082nT1.k);
                            if (obj == null) {
                                obj = null;
                            }
                            I0 i0 = (I0) obj;
                            if (i0 != null && (interfaceC0543Ff0 = (InterfaceC0543Ff0) i0.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
