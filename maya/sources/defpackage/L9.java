package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class L9 implements TG {
    public final ClipboardManager a;

    public L9(Context context) {
        this.a = (ClipboardManager) context.getSystemService("clipboard");
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x00bb, code lost:
    
        r16 = r1;
     */
    /* JADX WARN: Type inference failed for: r5v3, types: [tV, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C9119zd a() {
        int i;
        byte b = 2;
        int i2 = 0;
        ClipData primaryClip = this.a.getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        CharSequence text = itemAt != null ? itemAt.getText() : null;
        if (text == null) {
            return null;
        }
        if (!(text instanceof Spanned)) {
            return new C9119zd(6, text.toString(), null);
        }
        Spanned spanned = (Spanned) text;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, text.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        int length = annotationArr.length - 1;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                Annotation annotation = annotationArr[i3];
                if (TX2.b(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    int spanStart = spanned.getSpanStart(annotation);
                    int spanEnd = spanned.getSpanEnd(annotation);
                    String value = annotation.getValue();
                    ?? obj = new Object();
                    Parcel obtain = Parcel.obtain();
                    obj.a = obtain;
                    byte[] decode = Base64.decode(value, i2);
                    obtain.unmarshall(decode, i2, decode.length);
                    obtain.setDataPosition(i2);
                    long j = ZK.h;
                    long j2 = j;
                    long j3 = C7404sl2.c;
                    long j4 = j3;
                    C3370ce0 c3370ce0 = null;
                    C2510Yd0 c2510Yd0 = null;
                    C2614Zd0 c2614Zd0 = null;
                    String str = null;
                    C8663xo c8663xo = null;
                    C1085Kk2 c1085Kk2 = null;
                    C2224Vj2 c2224Vj2 = null;
                    C4601hY1 c4601hY1 = null;
                    while (true) {
                        Parcel parcel = obj.a;
                        if (parcel.dataAvail() <= 1) {
                            break;
                        }
                        byte readByte = parcel.readByte();
                        if (readByte == 1) {
                            if (parcel.dataAvail() < 8) {
                                break;
                            }
                            j = parcel.readLong();
                            int i4 = ZK.i;
                        } else if (readByte != b) {
                            int i5 = 3;
                            if (readByte == 3) {
                                if (parcel.dataAvail() < 4) {
                                    break;
                                }
                                c3370ce0 = new C3370ce0(parcel.readInt());
                                i2 = 0;
                            } else if (readByte == 4) {
                                if (parcel.dataAvail() < 1) {
                                    break;
                                }
                                byte readByte2 = parcel.readByte();
                                c2510Yd0 = new C2510Yd0((readByte2 != 0 && readByte2 == 1) ? 1 : 0);
                                b = 2;
                                i2 = 0;
                            } else if (readByte != 5) {
                                if (readByte == 6) {
                                    str = parcel.readString();
                                } else if (readByte == 7) {
                                    if (parcel.dataAvail() < 5) {
                                        break;
                                    }
                                    j4 = obj.a();
                                } else if (readByte == 8) {
                                    if (parcel.dataAvail() < 4) {
                                        break;
                                    }
                                    c8663xo = new C8663xo(parcel.readFloat());
                                } else if (readByte == 9) {
                                    if (parcel.dataAvail() < 8) {
                                        break;
                                    }
                                    c1085Kk2 = new C1085Kk2(parcel.readFloat(), parcel.readFloat());
                                } else if (readByte != 10) {
                                    if (readByte != 11) {
                                        i = 0;
                                        if (readByte == 12) {
                                            if (parcel.dataAvail() < 20) {
                                                break;
                                            }
                                            long readLong = parcel.readLong();
                                            int i6 = ZK.i;
                                            c4601hY1 = new C4601hY1(parcel.readFloat(), readLong, HO2.a(parcel.readFloat(), parcel.readFloat()));
                                        }
                                    } else {
                                        if (parcel.dataAvail() < 4) {
                                            break;
                                        }
                                        int readInt = parcel.readInt();
                                        boolean z = (readInt & 2) != 0;
                                        boolean z2 = (readInt & 1) != 0;
                                        C2224Vj2 c2224Vj22 = C2224Vj2.d;
                                        C2224Vj2 c2224Vj23 = C2224Vj2.c;
                                        if (z && z2) {
                                            List m = TK.m(c2224Vj22, c2224Vj23);
                                            i = 0;
                                            Integer num = 0;
                                            int size = m.size();
                                            for (int i7 = 0; i7 < size; i7++) {
                                                num = Integer.valueOf(num.intValue() | ((C2224Vj2) m.get(i7)).a);
                                            }
                                            c2224Vj2 = new C2224Vj2(num.intValue());
                                        } else {
                                            i = 0;
                                            if (z) {
                                                c2224Vj2 = c2224Vj22;
                                            } else {
                                                if (!z2) {
                                                    c2224Vj23 = C2224Vj2.b;
                                                }
                                                c2224Vj2 = c2224Vj23;
                                            }
                                        }
                                    }
                                    i2 = i;
                                    b = 2;
                                } else {
                                    if (parcel.dataAvail() < 8) {
                                        break;
                                    }
                                    j2 = parcel.readLong();
                                    int i8 = ZK.i;
                                }
                                b = 2;
                                i2 = 0;
                            } else {
                                if (parcel.dataAvail() < 1) {
                                    break;
                                }
                                byte readByte3 = parcel.readByte();
                                if (readByte3 != 0) {
                                    if (readByte3 == 1) {
                                        i5 = 1;
                                    } else if (readByte3 != 3) {
                                        if (readByte3 == 2) {
                                            i5 = 2;
                                        }
                                    }
                                    c2614Zd0 = new C2614Zd0(i5);
                                    b = 2;
                                    i2 = 0;
                                }
                                i5 = 0;
                                c2614Zd0 = new C2614Zd0(i5);
                                b = 2;
                                i2 = 0;
                            }
                        } else {
                            if (parcel.dataAvail() < 5) {
                                break;
                            }
                            j3 = obj.a();
                            i2 = 0;
                        }
                    }
                    i = 0;
                    arrayList.add(new C8869yd(new C7494t72(j, j3, c3370ce0, c2510Yd0, c2614Zd0, null, str, j4, c8663xo, c1085Kk2, null, j2, c2224Vj2, c4601hY1, 49152), spanStart, spanEnd));
                } else {
                    i = i2;
                }
                if (i3 == length) {
                    break;
                }
                i3++;
                i2 = i;
                b = 2;
            }
        }
        return new C9119zd(4, text.toString(), arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [tV, java.lang.Object] */
    public final void b(C9119zd c9119zd) {
        boolean isEmpty = c9119zd.b().isEmpty();
        String str = c9119zd.N;
        if (!isEmpty) {
            SpannableString spannableString = new SpannableString(str);
            ?? obj = new Object();
            obj.a = Parcel.obtain();
            List b = c9119zd.b();
            int size = b.size();
            for (int i = 0; i < size; i++) {
                C8869yd c8869yd = (C8869yd) b.get(i);
                C7494t72 c7494t72 = (C7494t72) c8869yd.a;
                obj.a.recycle();
                obj.a = Parcel.obtain();
                long a = c7494t72.a.a();
                long j = ZK.h;
                if (!ZK.c(a, j)) {
                    obj.b((byte) 1);
                    obj.a.writeLong(c7494t72.a.a());
                }
                long j2 = C7404sl2.c;
                long j3 = c7494t72.b;
                byte b2 = 2;
                if (!C7404sl2.a(j3, j2)) {
                    obj.b((byte) 2);
                    obj.d(j3);
                }
                C3370ce0 c3370ce0 = c7494t72.c;
                if (c3370ce0 != null) {
                    obj.b((byte) 3);
                    obj.a.writeInt(c3370ce0.N);
                }
                C2510Yd0 c2510Yd0 = c7494t72.d;
                if (c2510Yd0 != null) {
                    obj.b((byte) 4);
                    int i2 = c2510Yd0.a;
                    obj.b((!C2510Yd0.a(i2, 0) && C2510Yd0.a(i2, 1)) ? (byte) 1 : (byte) 0);
                }
                C2614Zd0 c2614Zd0 = c7494t72.e;
                if (c2614Zd0 != null) {
                    obj.b((byte) 5);
                    int i3 = c2614Zd0.a;
                    if (!C2614Zd0.a(i3, 0)) {
                        if (C2614Zd0.a(i3, 1)) {
                            b2 = 1;
                        } else if (!C2614Zd0.a(i3, 2)) {
                            if (C2614Zd0.a(i3, 3)) {
                                b2 = 3;
                            }
                        }
                        obj.b(b2);
                    }
                    b2 = 0;
                    obj.b(b2);
                }
                String str2 = c7494t72.g;
                if (str2 != null) {
                    obj.b((byte) 6);
                    obj.a.writeString(str2);
                }
                long j4 = c7494t72.h;
                if (!C7404sl2.a(j4, j2)) {
                    obj.b((byte) 7);
                    obj.d(j4);
                }
                C8663xo c8663xo = c7494t72.i;
                if (c8663xo != null) {
                    obj.b((byte) 8);
                    obj.c(c8663xo.a);
                }
                C1085Kk2 c1085Kk2 = c7494t72.j;
                if (c1085Kk2 != null) {
                    obj.b((byte) 9);
                    obj.c(c1085Kk2.a);
                    obj.c(c1085Kk2.b);
                }
                long j5 = c7494t72.l;
                if (!ZK.c(j5, j)) {
                    obj.b((byte) 10);
                    obj.a.writeLong(j5);
                }
                C2224Vj2 c2224Vj2 = c7494t72.m;
                if (c2224Vj2 != null) {
                    obj.b((byte) 11);
                    obj.a.writeInt(c2224Vj2.a);
                }
                C4601hY1 c4601hY1 = c7494t72.n;
                if (c4601hY1 != null) {
                    obj.b((byte) 12);
                    obj.a.writeLong(c4601hY1.a);
                    long j6 = c4601hY1.b;
                    obj.c(C7891ui1.e(j6));
                    obj.c(C7891ui1.f(j6));
                    obj.c(c4601hY1.c);
                }
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(obj.a.marshall(), 0)), c8869yd.b, c8869yd.c, 33);
            }
            str = spannableString;
        }
        this.a.setPrimaryClip(ClipData.newPlainText("plain text", str));
    }
}
