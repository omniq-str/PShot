package T0;

/* loaded from: classes.dex */
public abstract class i extends J0.b {

    /* renamed from: c, reason: collision with root package name */
    public final int f912c;

    /* renamed from: d, reason: collision with root package name */
    public final int f913d;

    public i(int i2, int i3) {
        this.f912c = i2;
        this.f913d = i3;
    }

    public abstract String e();

    public String f() {
        int i2 = this.f912c;
        if (i2 == 65281) {
            return "For temporary private use in arithmetic coding";
        }
        if (i2 == 65534) {
            return "Comment";
        }
        switch (i2) {
            case 65472:
                return "Start Of Frame, Baseline Dct, Huffman coding";
            case 65473:
                return "Start Of Frame, Extended sequential Dct, Huffman coding";
            case 65474:
                return "Start Of Frame, Progressive Dct, Huffman coding";
            case 65475:
                return "Start Of Frame, Lossless (sequential), Huffman coding";
            case 65476:
                return "Define Huffman table(s)";
            case 65477:
                return "Start Of Frame, Differential sequential Dct, Huffman coding";
            case 65478:
                return "Start Of Frame, Differential progressive Dct, Huffman coding";
            case 65479:
                return "Start Of Frame, Differential lossless (sequential), Huffman coding";
            case 65480:
                return "Start Of Frame, Reserved for JPEG extensions, arithmetic coding";
            case 65481:
                return "Start Of Frame, Extended sequential Dct, arithmetic coding";
            case 65482:
                return "Start Of Frame, Progressive Dct, arithmetic coding";
            case 65483:
                return "Start Of Frame, Lossless (sequential), arithmetic coding";
            case 65484:
                return "Define arithmetic coding conditioning(s)";
            case 65485:
                return "Start Of Frame, Differential sequential Dct, arithmetic coding";
            case 65486:
                return "Start Of Frame, Differential progressive Dct, arithmetic coding";
            case 65487:
                return "Start Of Frame, Differential lossless (sequential), arithmetic coding";
            case 65488:
                return "Restart with modulo 8 count 0";
            case 65489:
                return "Restart with modulo 8 count 1";
            case 65490:
                return "Restart with modulo 8 count 2";
            case 65491:
                return "Restart with modulo 8 count 3";
            case 65492:
                return "Restart with modulo 8 count 4";
            case 65493:
                return "Restart with modulo 8 count 5";
            case 65494:
                return "Restart with modulo 8 count 6";
            case 65495:
                return "Restart with modulo 8 count 7";
            case 65496:
                return "Start of image";
            case 65497:
                return "End of image";
            case 65498:
                return "Start of scan";
            case 65499:
                return "Define quantization table(s)";
            case 65500:
                return "Define number of lines";
            case 65501:
                return "Define restart interval";
            case 65502:
                return "Define hierarchical progression";
            case 65503:
                return "Expand reference component(s)";
            default:
                if (i2 >= 65282 && i2 <= 65471) {
                    return "Reserved";
                }
                if (i2 >= 65504 && i2 <= 65519) {
                    return "APP" + (this.f912c - 65504);
                }
                if (i2 < 65520 || i2 > 65533) {
                    return "Unknown";
                }
                return "JPG" + (this.f912c - 65504);
        }
    }

    public String toString() {
        return "[Segment: " + e() + "]";
    }
}
