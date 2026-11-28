package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/* renamed from: xm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8655xm {
    public boolean a;

    public static C5458kz a(C5458kz c5458kz) {
        C5207jz c5207jz = new C5207jz();
        c5207jz.c = c5458kz.c;
        Iterator it = Collections.unmodifiableList(c5458kz.a).iterator();
        while (it.hasNext()) {
            c5207jz.a.add((AbstractC4842iW) it.next());
        }
        c5207jz.c(c5458kz.b);
        C0120Bd1 g = C0120Bd1.g();
        g.p(C2377Ww.D(CaptureRequest.FLASH_MODE), 0);
        c5207jz.c(new C4804iM1(C7411sn1.e(g), 17));
        return c5207jz.d();
    }

    public static String c(MediaFormat mediaFormat, MediaCodecInfo[] mediaCodecInfoArr) {
        int i;
        Integer num;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        int i2;
        String string = mediaFormat.getString("mime");
        Integer num2 = null;
        if (string == null) {
            return null;
        }
        int length = mediaCodecInfoArr.length;
        for (0; i < length; i + 1) {
            MediaCodecInfo mediaCodecInfo = mediaCodecInfoArr[i];
            if (mediaCodecInfo.isEncoder()) {
                try {
                    capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(string);
                    boolean z = true;
                    AbstractC9082zT2.d("MIME type is not supported", capabilitiesForType != null);
                    if (mediaFormat.containsKey("bitrate")) {
                        MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                        if (videoCapabilities == null) {
                            z = false;
                        }
                        AbstractC9082zT2.d("Not video codec", z);
                        num = Integer.valueOf(mediaFormat.getInteger("bitrate"));
                        try {
                            i2 = videoCapabilities.getBitrateRange().clamp(num).intValue();
                            mediaFormat.setInteger("bitrate", i2);
                        } catch (IllegalArgumentException unused) {
                            i = num == null ? i + 1 : 0;
                            mediaFormat.setInteger("bitrate", num.intValue());
                        } catch (Throwable th) {
                            th = th;
                            num2 = num;
                            if (num2 != null) {
                                mediaFormat.setInteger("bitrate", num2.intValue());
                            }
                            throw th;
                        }
                    } else {
                        i2 = -1;
                        num = null;
                    }
                } catch (IllegalArgumentException unused2) {
                    num = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                if (capabilitiesForType.isFormatSupported(mediaFormat)) {
                    String.format("No encoder found that supports requested bitrate. Adjusting bitrate to nearest supported bitrate [requested: %dbps, nearest: %dbps]", num, Integer.valueOf(i2));
                    String name = mediaCodecInfo.getName();
                    if (num != null) {
                        mediaFormat.setInteger("bitrate", num.intValue());
                    }
                    return name;
                }
                if (num == null) {
                }
                mediaFormat.setInteger("bitrate", num.intValue());
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x013a, code lost:
    
        if (r9 == 1080) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x013c, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x015a, code lost:
    
        if (r9 == 2160) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MediaCodec b(MediaFormat mediaFormat) {
        boolean z;
        int length;
        int i;
        int i2 = 1;
        MediaCodecList mediaCodecList = new MediaCodecList(1);
        Integer num = null;
        try {
            if (this.a && mediaFormat.containsKey("frame-rate")) {
                Integer valueOf = Integer.valueOf(mediaFormat.getInteger("frame-rate"));
                try {
                    mediaFormat.setString("frame-rate", null);
                    num = valueOf;
                } catch (Throwable th) {
                    th = th;
                    num = valueOf;
                    if (num != null) {
                        mediaFormat.setInteger("frame-rate", num.intValue());
                    }
                    throw th;
                }
            }
            String findEncoderForFormat = mediaCodecList.findEncoderForFormat(mediaFormat);
            if (findEncoderForFormat == null) {
                findEncoderForFormat = c(mediaFormat, mediaCodecList.getCodecInfos());
            }
            String str = findEncoderForFormat;
            if (num != null) {
                mediaFormat.setInteger("frame-rate", num.intValue());
            }
            try {
                if (!TextUtils.isEmpty(str)) {
                    return MediaCodec.createByCodecName(str);
                }
                String string = mediaFormat.getString("mime");
                MediaCodec createEncoderByType = MediaCodec.createEncoderByType(string);
                AbstractC5285kH2.f(string, createEncoderByType, mediaFormat);
                mediaFormat.toString();
                return createEncoderByType;
            } catch (IOException e) {
                e = e;
                if (((S61) KX.a.b(S61.class)) != null) {
                    List list = S61.a;
                    String str2 = Build.BRAND;
                    if (("Nokia".equalsIgnoreCase(str2) && "Nokia 1".equalsIgnoreCase(Build.MODEL)) || (("motorola".equalsIgnoreCase(str2) && "moto c".equalsIgnoreCase(Build.MODEL)) || (("infinix".equalsIgnoreCase(str2) && "infinix x650".equalsIgnoreCase(Build.MODEL)) || (("LGE".equalsIgnoreCase(str2) && "LG-X230".equalsIgnoreCase(Build.MODEL)) || ("positivo".equalsIgnoreCase(str2) && "twist 2 pro".equalsIgnoreCase(Build.MODEL)))))) {
                        z = "video/mp4v-es".equalsIgnoreCase(mediaFormat.getString("mime"));
                    } else if (("Huawei".equalsIgnoreCase(str2) && "mha-l29".equalsIgnoreCase(Build.MODEL)) || ("Redmi".equalsIgnoreCase(str2) && "Redmi Note 8 Pro".equalsIgnoreCase(Build.MODEL))) {
                        String string2 = mediaFormat.getString("mime");
                        if (string2 != null && string2.contains("video/")) {
                            int integer = mediaFormat.getInteger("width");
                            int integer2 = mediaFormat.getInteger("height");
                            if (integer == 3840) {
                            }
                        }
                    } else if (S61.a.contains(Build.MODEL.toLowerCase(Locale.US)) && "video/avc".equalsIgnoreCase(mediaFormat.getString("mime"))) {
                        int integer3 = mediaFormat.getInteger("width");
                        int integer4 = mediaFormat.getInteger("height");
                        if (integer3 == 1920) {
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("[Start] Dump MediaCodecList for mediaFormat " + mediaFormat);
                    sb.append("\n");
                    String string3 = mediaFormat.getString("mime");
                    MediaCodecInfo[] codecInfos = mediaCodecList.getCodecInfos();
                    length = codecInfos.length;
                    for (i = 0; i < length; i += i2) {
                        MediaCodecInfo mediaCodecInfo = codecInfos[i];
                        if (mediaCodecInfo.isEncoder()) {
                            try {
                                AbstractC9082zT2.e(string3 != null ? i2 : 0);
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(string3);
                                AbstractC9082zT2.e(capabilitiesForType != null ? i2 : 0);
                                sb.append("[Start] [" + mediaCodecInfo.getName() + "]");
                                sb.append("\n");
                                AbstractC5285kH2.g(sb, capabilitiesForType, mediaFormat);
                                sb.append("[End] [" + mediaCodecInfo.getName() + "]");
                                sb.append("\n");
                            } catch (IllegalArgumentException unused) {
                                sb.append("[" + mediaCodecInfo.getName() + "] does not support mime " + string3);
                                sb.append("\n");
                            }
                            i2 = 1;
                        }
                    }
                    String g = AbstractC6454oy.g(sb, "[End] Dump MediaCodecList", "\n");
                    if (YZ2.a(4, "DebugUtils")) {
                        Scanner scanner = new Scanner(g);
                        while (scanner.hasNextLine()) {
                            scanner.nextLine();
                        }
                    }
                    throw new Exception("Encoder cannot created: " + str + ", isMediaFormatInQuirk: " + z + "\n" + g, e);
                }
                z = false;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[Start] Dump MediaCodecList for mediaFormat " + mediaFormat);
                sb2.append("\n");
                String string32 = mediaFormat.getString("mime");
                MediaCodecInfo[] codecInfos2 = mediaCodecList.getCodecInfos();
                length = codecInfos2.length;
                while (i < length) {
                }
                String g2 = AbstractC6454oy.g(sb2, "[End] Dump MediaCodecList", "\n");
                if (YZ2.a(4, "DebugUtils")) {
                }
                throw new Exception("Encoder cannot created: " + str + ", isMediaFormatInQuirk: " + z + "\n" + g2, e);
            } catch (IllegalArgumentException e2) {
                e = e2;
                if (((S61) KX.a.b(S61.class)) != null) {
                }
                z = false;
                StringBuilder sb22 = new StringBuilder();
                sb22.append("[Start] Dump MediaCodecList for mediaFormat " + mediaFormat);
                sb22.append("\n");
                String string322 = mediaFormat.getString("mime");
                MediaCodecInfo[] codecInfos22 = mediaCodecList.getCodecInfos();
                length = codecInfos22.length;
                while (i < length) {
                }
                String g22 = AbstractC6454oy.g(sb22, "[End] Dump MediaCodecList", "\n");
                if (YZ2.a(4, "DebugUtils")) {
                }
                throw new Exception("Encoder cannot created: " + str + ", isMediaFormatInQuirk: " + z + "\n" + g22, e);
            } catch (NullPointerException e3) {
                e = e3;
                if (((S61) KX.a.b(S61.class)) != null) {
                }
                z = false;
                StringBuilder sb222 = new StringBuilder();
                sb222.append("[Start] Dump MediaCodecList for mediaFormat " + mediaFormat);
                sb222.append("\n");
                String string3222 = mediaFormat.getString("mime");
                MediaCodecInfo[] codecInfos222 = mediaCodecList.getCodecInfos();
                length = codecInfos222.length;
                while (i < length) {
                }
                String g222 = AbstractC6454oy.g(sb222, "[End] Dump MediaCodecList", "\n");
                if (YZ2.a(4, "DebugUtils")) {
                }
                throw new Exception("Encoder cannot created: " + str + ", isMediaFormatInQuirk: " + z + "\n" + g222, e);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean d(ArrayList arrayList, boolean z) {
        if (!this.a || !z) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ((CaptureRequest) it.next()).get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }

    public boolean e(ArrayList arrayList, boolean z) {
        if (this.a && z) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) ((CaptureRequest) it.next()).get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (intValue == 2 || intValue == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public C8655xm(int i) {
        switch (i) {
            case 5:
                this.a = ((C5361ka2) MX.a.b(C5361ka2.class)) != null;
                return;
            case 6:
                this.a = JX.a.b(C3368cd2.class) != null;
                return;
            case 7:
                this.a = MX.a.b(C4411gn2.class) != null;
                return;
            default:
                this.a = false;
                return;
        }
    }
}
