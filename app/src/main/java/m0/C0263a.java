package m0;

import g0.AbstractC0218f;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;

/* renamed from: m0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0263a implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    private final Reader f5191a;

    /* renamed from: i, reason: collision with root package name */
    private long f5199i;

    /* renamed from: j, reason: collision with root package name */
    private int f5200j;

    /* renamed from: k, reason: collision with root package name */
    private String f5201k;

    /* renamed from: l, reason: collision with root package name */
    private int[] f5202l;

    /* renamed from: n, reason: collision with root package name */
    private String[] f5204n;

    /* renamed from: o, reason: collision with root package name */
    private int[] f5205o;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5192b = false;

    /* renamed from: c, reason: collision with root package name */
    private final char[] f5193c = new char[1024];

    /* renamed from: d, reason: collision with root package name */
    private int f5194d = 0;

    /* renamed from: e, reason: collision with root package name */
    private int f5195e = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f5196f = 0;

    /* renamed from: g, reason: collision with root package name */
    private int f5197g = 0;

    /* renamed from: h, reason: collision with root package name */
    int f5198h = 0;

    /* renamed from: m, reason: collision with root package name */
    private int f5203m = 1;

    /* renamed from: m0.a$a, reason: collision with other inner class name */
    class C0058a extends AbstractC0218f {
        C0058a() {
        }

        @Override // g0.AbstractC0218f
        public void a(C0263a c0263a) throws IOException {
            int iE = c0263a.f5198h;
            if (iE == 0) {
                iE = c0263a.e();
            }
            if (iE == 13) {
                c0263a.f5198h = 9;
                return;
            }
            if (iE == 12) {
                c0263a.f5198h = 8;
                return;
            }
            if (iE == 14) {
                c0263a.f5198h = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + c0263a.z() + c0263a.o());
        }
    }

    static {
        AbstractC0218f.f4836a = new C0058a();
    }

    public C0263a(Reader reader) {
        int[] iArr = new int[32];
        this.f5202l = iArr;
        iArr[0] = 6;
        this.f5204n = new String[32];
        this.f5205o = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f5191a = reader;
    }

    private int A() {
        String str;
        String str2;
        int i2;
        char c2 = this.f5193c[this.f5194d];
        if (c2 == 't' || c2 == 'T') {
            str = "true";
            str2 = "TRUE";
            i2 = 5;
        } else if (c2 == 'f' || c2 == 'F') {
            str = "false";
            str2 = "FALSE";
            i2 = 6;
        } else {
            if (c2 != 'n' && c2 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i2 = 7;
        }
        int length = str.length();
        for (int i3 = 1; i3 < length; i3++) {
            if (this.f5194d + i3 >= this.f5195e && !h(i3 + 1)) {
                return 0;
            }
            char c3 = this.f5193c[this.f5194d + i3];
            if (c3 != str.charAt(i3) && c3 != str2.charAt(i3)) {
                return 0;
            }
        }
        if ((this.f5194d + length < this.f5195e || h(length + 1)) && n(this.f5193c[this.f5194d + length])) {
            return 0;
        }
        this.f5194d += length;
        this.f5198h = i2;
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0091, code lost:
    
        if (n(r14) != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0093, code lost:
    
        if (r9 != 2) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0095, code lost:
    
        if (r10 == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x009b, code lost:
    
        if (r11 != Long.MIN_VALUE) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x009d, code lost:
    
        if (r13 == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a3, code lost:
    
        if (r11 != 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a5, code lost:
    
        if (r13 != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a7, code lost:
    
        if (r13 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00aa, code lost:
    
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ab, code lost:
    
        r18.f5199i = r11;
        r18.f5194d += r8;
        r18.f5198h = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b6, code lost:
    
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b7, code lost:
    
        if (r9 == 2) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00ba, code lost:
    
        if (r9 == 4) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00bd, code lost:
    
        if (r9 != 7) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00c0, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00c2, code lost:
    
        r18.f5200j = r8;
        r18.f5198h = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00c8, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00c9, code lost:
    
        return 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int B() {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.C0263a.B():int");
    }

    private void C(int i2) {
        int i3 = this.f5203m;
        int[] iArr = this.f5202l;
        if (i3 == iArr.length) {
            int i4 = i3 * 2;
            this.f5202l = Arrays.copyOf(iArr, i4);
            this.f5205o = Arrays.copyOf(this.f5205o, i4);
            this.f5204n = (String[]) Arrays.copyOf(this.f5204n, i4);
        }
        int[] iArr2 = this.f5202l;
        int i5 = this.f5203m;
        this.f5203m = i5 + 1;
        iArr2[i5] = i2;
    }

    private char D() throws IOException {
        int i2;
        if (this.f5194d == this.f5195e && !h(1)) {
            throw K("Unterminated escape sequence");
        }
        char[] cArr = this.f5193c;
        int i3 = this.f5194d;
        int i4 = i3 + 1;
        this.f5194d = i4;
        char c2 = cArr[i3];
        if (c2 == '\n') {
            this.f5196f++;
            this.f5197g = i4;
        } else if (c2 != '\"' && c2 != '\'' && c2 != '/' && c2 != '\\') {
            if (c2 == 'b') {
                return '\b';
            }
            if (c2 == 'f') {
                return '\f';
            }
            if (c2 == 'n') {
                return '\n';
            }
            if (c2 == 'r') {
                return '\r';
            }
            if (c2 == 't') {
                return '\t';
            }
            if (c2 != 'u') {
                throw K("Invalid escape sequence");
            }
            if (i3 + 5 > this.f5195e && !h(4)) {
                throw K("Unterminated escape sequence");
            }
            int i5 = this.f5194d;
            int i6 = i5 + 4;
            char c3 = 0;
            while (i5 < i6) {
                char c4 = this.f5193c[i5];
                char c5 = (char) (c3 << 4);
                if (c4 >= '0' && c4 <= '9') {
                    i2 = c4 - '0';
                } else if (c4 >= 'a' && c4 <= 'f') {
                    i2 = c4 - 'W';
                } else {
                    if (c4 < 'A' || c4 > 'F') {
                        throw new NumberFormatException("\\u" + new String(this.f5193c, this.f5194d, 4));
                    }
                    i2 = c4 - '7';
                }
                c3 = (char) (c5 + i2);
                i5++;
            }
            this.f5194d += 4;
            return c3;
        }
        return c2;
    }

    private void F(char c2) throws IOException {
        char[] cArr = this.f5193c;
        do {
            int i2 = this.f5194d;
            int i3 = this.f5195e;
            while (i2 < i3) {
                int i4 = i2 + 1;
                char c3 = cArr[i2];
                if (c3 == c2) {
                    this.f5194d = i4;
                    return;
                }
                if (c3 == '\\') {
                    this.f5194d = i4;
                    D();
                    i2 = this.f5194d;
                    i3 = this.f5195e;
                } else {
                    if (c3 == '\n') {
                        this.f5196f++;
                        this.f5197g = i4;
                    }
                    i2 = i4;
                }
            }
            this.f5194d = i2;
        } while (h(1));
        throw K("Unterminated string");
    }

    private boolean G(String str) {
        int length = str.length();
        while (true) {
            if (this.f5194d + length > this.f5195e && !h(length)) {
                return false;
            }
            char[] cArr = this.f5193c;
            int i2 = this.f5194d;
            if (cArr[i2] != '\n') {
                for (int i3 = 0; i3 < length; i3++) {
                    if (this.f5193c[this.f5194d + i3] != str.charAt(i3)) {
                        break;
                    }
                }
                return true;
            }
            this.f5196f++;
            this.f5197g = i2 + 1;
            this.f5194d++;
        }
    }

    private void H() {
        char c2;
        do {
            if (this.f5194d >= this.f5195e && !h(1)) {
                return;
            }
            char[] cArr = this.f5193c;
            int i2 = this.f5194d;
            int i3 = i2 + 1;
            this.f5194d = i3;
            c2 = cArr[i2];
            if (c2 == '\n') {
                this.f5196f++;
                this.f5197g = i3;
                return;
            }
        } while (c2 != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        c();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void I() throws java.io.IOException {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.f5194d
            int r2 = r1 + r0
            int r3 = r4.f5195e
            if (r2 >= r3) goto L51
            char[] r2 = r4.f5193c
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.c()
        L4b:
            int r1 = r4.f5194d
            int r1 = r1 + r0
            r4.f5194d = r1
            return
        L51:
            int r1 = r1 + r0
            r4.f5194d = r1
            r0 = 1
            boolean r0 = r4.h(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.C0263a.I():void");
    }

    private IOException K(String str) throws d {
        throw new d(str + o());
    }

    private void c() throws IOException {
        if (!this.f5192b) {
            throw K("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void d() throws IOException {
        u(true);
        int i2 = this.f5194d;
        this.f5194d = i2 - 1;
        if (i2 + 4 <= this.f5195e || h(5)) {
            int i3 = this.f5194d;
            char[] cArr = this.f5193c;
            if (cArr[i3] == ')' && cArr[i3 + 1] == ']' && cArr[i3 + 2] == '}' && cArr[i3 + 3] == '\'' && cArr[i3 + 4] == '\n') {
                this.f5194d = i3 + 5;
            }
        }
    }

    private boolean h(int i2) throws IOException {
        int i3;
        int i4;
        char[] cArr = this.f5193c;
        int i5 = this.f5197g;
        int i6 = this.f5194d;
        this.f5197g = i5 - i6;
        int i7 = this.f5195e;
        if (i7 != i6) {
            int i8 = i7 - i6;
            this.f5195e = i8;
            System.arraycopy(cArr, i6, cArr, 0, i8);
        } else {
            this.f5195e = 0;
        }
        this.f5194d = 0;
        do {
            Reader reader = this.f5191a;
            int i9 = this.f5195e;
            int i10 = reader.read(cArr, i9, cArr.length - i9);
            if (i10 == -1) {
                return false;
            }
            i3 = this.f5195e + i10;
            this.f5195e = i3;
            if (this.f5196f == 0 && (i4 = this.f5197g) == 0 && i3 > 0 && cArr[0] == 65279) {
                this.f5194d++;
                this.f5197g = i4 + 1;
                i2++;
            }
        } while (i3 < i2);
        return true;
    }

    private String j(boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i2 = 0;
        while (true) {
            int i3 = this.f5203m;
            if (i2 >= i3) {
                return sb.toString();
            }
            int i4 = this.f5202l[i2];
            if (i4 == 1 || i4 == 2) {
                int i5 = this.f5205o[i2];
                if (z2 && i5 > 0 && i2 == i3 - 1) {
                    i5--;
                }
                sb.append('[');
                sb.append(i5);
                sb.append(']');
            } else if (i4 == 3 || i4 == 4 || i4 == 5) {
                sb.append('.');
                String str = this.f5204n[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
            i2++;
        }
    }

    private boolean n(char c2) throws IOException {
        if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
            return false;
        }
        if (c2 != '#') {
            if (c2 == ',') {
                return false;
            }
            if (c2 != '/' && c2 != '=') {
                if (c2 == '{' || c2 == '}' || c2 == ':') {
                    return false;
                }
                if (c2 != ';') {
                    switch (c2) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        c();
        return false;
    }

    private int u(boolean z2) throws IOException {
        char[] cArr = this.f5193c;
        int i2 = this.f5194d;
        int i3 = this.f5195e;
        while (true) {
            if (i2 == i3) {
                this.f5194d = i2;
                if (!h(1)) {
                    if (!z2) {
                        return -1;
                    }
                    throw new EOFException("End of input" + o());
                }
                i2 = this.f5194d;
                i3 = this.f5195e;
            }
            int i4 = i2 + 1;
            char c2 = cArr[i2];
            if (c2 == '\n') {
                this.f5196f++;
                this.f5197g = i4;
            } else if (c2 != ' ' && c2 != '\r' && c2 != '\t') {
                if (c2 == '/') {
                    this.f5194d = i4;
                    if (i4 == i3) {
                        this.f5194d = i2;
                        boolean zH = h(2);
                        this.f5194d++;
                        if (!zH) {
                            return c2;
                        }
                    }
                    c();
                    int i5 = this.f5194d;
                    char c3 = cArr[i5];
                    if (c3 == '*') {
                        this.f5194d = i5 + 1;
                        if (!G("*/")) {
                            throw K("Unterminated comment");
                        }
                        i2 = this.f5194d + 2;
                        i3 = this.f5195e;
                    } else {
                        if (c3 != '/') {
                            return c2;
                        }
                        this.f5194d = i5 + 1;
                        H();
                        i2 = this.f5194d;
                        i3 = this.f5195e;
                    }
                } else {
                    if (c2 != '#') {
                        this.f5194d = i4;
                        return c2;
                    }
                    this.f5194d = i4;
                    c();
                    H();
                    i2 = this.f5194d;
                    i3 = this.f5195e;
                }
            }
            i2 = i4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        r1.append(r0, r3, r2 - r3);
        r9.f5194d = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String w(char r10) throws java.io.IOException {
        /*
            r9 = this;
            char[] r0 = r9.f5193c
            r1 = 0
        L3:
            int r2 = r9.f5194d
            int r3 = r9.f5195e
        L7:
            r4 = r3
            r3 = r2
        L9:
            r5 = 16
            r6 = 1
            if (r2 >= r4) goto L5a
            int r7 = r2 + 1
            char r2 = r0[r2]
            if (r2 != r10) goto L28
            r9.f5194d = r7
            int r7 = r7 - r3
            int r7 = r7 - r6
            if (r1 != 0) goto L20
            java.lang.String r9 = new java.lang.String
            r9.<init>(r0, r3, r7)
            return r9
        L20:
            r1.append(r0, r3, r7)
            java.lang.String r9 = r1.toString()
            return r9
        L28:
            r8 = 92
            if (r2 != r8) goto L4d
            r9.f5194d = r7
            int r7 = r7 - r3
            int r2 = r7 + (-1)
            if (r1 != 0) goto L3e
            int r7 = r7 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r4 = java.lang.Math.max(r7, r5)
            r1.<init>(r4)
        L3e:
            r1.append(r0, r3, r2)
            char r2 = r9.D()
            r1.append(r2)
            int r2 = r9.f5194d
            int r3 = r9.f5195e
            goto L7
        L4d:
            r5 = 10
            if (r2 != r5) goto L58
            int r2 = r9.f5196f
            int r2 = r2 + r6
            r9.f5196f = r2
            r9.f5197g = r7
        L58:
            r2 = r7
            goto L9
        L5a:
            if (r1 != 0) goto L6a
            int r1 = r2 - r3
            int r1 = r1 * 2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r5)
            r4.<init>(r1)
            r1 = r4
        L6a:
            int r4 = r2 - r3
            r1.append(r0, r3, r4)
            r9.f5194d = r2
            boolean r2 = r9.h(r6)
            if (r2 == 0) goto L78
            goto L3
        L78:
            java.lang.String r10 = "Unterminated string"
            java.io.IOException r9 = r9.K(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.C0263a.w(char):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        c();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String y() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = r1
        L3:
            int r3 = r6.f5194d
            int r4 = r3 + r2
            int r5 = r6.f5195e
            if (r4 >= r5) goto L4e
            char[] r4 = r6.f5193c
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5c
            r4 = 10
            if (r3 == r4) goto L5c
            r4 = 12
            if (r3 == r4) goto L5c
            r4 = 13
            if (r3 == r4) goto L5c
            r4 = 32
            if (r3 == r4) goto L5c
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5c
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5c
            r4 = 58
            if (r3 == r4) goto L5c
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5c;
                case 92: goto L4a;
                case 93: goto L5c;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r6.c()
            goto L5c
        L4e:
            char[] r3 = r6.f5193c
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.h(r3)
            if (r3 == 0) goto L5c
            goto L3
        L5c:
            r1 = r2
            goto L7e
        L5e:
            if (r0 != 0) goto L6b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L6b:
            char[] r3 = r6.f5193c
            int r4 = r6.f5194d
            r0.append(r3, r4, r2)
            int r3 = r6.f5194d
            int r3 = r3 + r2
            r6.f5194d = r3
            r2 = 1
            boolean r2 = r6.h(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r0 != 0) goto L8a
            java.lang.String r0 = new java.lang.String
            char[] r2 = r6.f5193c
            int r3 = r6.f5194d
            r0.<init>(r2, r3, r1)
            goto L95
        L8a:
            char[] r2 = r6.f5193c
            int r3 = r6.f5194d
            r0.append(r2, r3, r1)
            java.lang.String r0 = r0.toString()
        L95:
            int r2 = r6.f5194d
            int r2 = r2 + r1
            r6.f5194d = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.C0263a.y():java.lang.String");
    }

    public final void E(boolean z2) {
        this.f5192b = z2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void J() throws IOException {
        int i2 = 0;
        do {
            int iE = this.f5198h;
            if (iE == 0) {
                iE = e();
            }
            switch (iE) {
                case 1:
                    C(3);
                    i2++;
                    this.f5198h = 0;
                    break;
                case 2:
                    if (i2 == 0) {
                        this.f5204n[this.f5203m - 1] = null;
                    }
                    this.f5203m--;
                    i2--;
                    this.f5198h = 0;
                    break;
                case 3:
                    C(1);
                    i2++;
                    this.f5198h = 0;
                    break;
                case 4:
                    this.f5203m--;
                    i2--;
                    this.f5198h = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.f5198h = 0;
                    break;
                case 8:
                    F('\'');
                    this.f5198h = 0;
                    break;
                case 9:
                    F('\"');
                    this.f5198h = 0;
                    break;
                case 10:
                    I();
                    this.f5198h = 0;
                    break;
                case 12:
                    F('\'');
                    if (i2 == 0) {
                        this.f5204n[this.f5203m - 1] = "<skipped>";
                    }
                    this.f5198h = 0;
                    break;
                case 13:
                    F('\"');
                    if (i2 == 0) {
                        this.f5204n[this.f5203m - 1] = "<skipped>";
                    }
                    this.f5198h = 0;
                    break;
                case 14:
                    I();
                    if (i2 == 0) {
                        this.f5204n[this.f5203m - 1] = "<skipped>";
                    }
                    this.f5198h = 0;
                    break;
                case 16:
                    this.f5194d += this.f5200j;
                    this.f5198h = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i2 > 0);
        int[] iArr = this.f5205o;
        int i3 = this.f5203m - 1;
        iArr[i3] = iArr[i3] + 1;
    }

    public void a() throws IOException {
        int iE = this.f5198h;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 3) {
            C(1);
            this.f5205o[this.f5203m - 1] = 0;
            this.f5198h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + z() + o());
        }
    }

    public void b() throws IOException {
        int iE = this.f5198h;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 1) {
            C(3);
            this.f5198h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + z() + o());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5198h = 0;
        this.f5202l[0] = 8;
        this.f5203m = 1;
        this.f5191a.close();
    }

    int e() throws IOException {
        int iU;
        int[] iArr = this.f5202l;
        int i2 = this.f5203m;
        int i3 = iArr[i2 - 1];
        if (i3 == 1) {
            iArr[i2 - 1] = 2;
        } else if (i3 == 2) {
            int iU2 = u(true);
            if (iU2 != 44) {
                if (iU2 != 59) {
                    if (iU2 != 93) {
                        throw K("Unterminated array");
                    }
                    this.f5198h = 4;
                    return 4;
                }
                c();
            }
        } else {
            if (i3 == 3 || i3 == 5) {
                iArr[i2 - 1] = 4;
                if (i3 == 5 && (iU = u(true)) != 44) {
                    if (iU != 59) {
                        if (iU != 125) {
                            throw K("Unterminated object");
                        }
                        this.f5198h = 2;
                        return 2;
                    }
                    c();
                }
                int iU3 = u(true);
                if (iU3 == 34) {
                    this.f5198h = 13;
                    return 13;
                }
                if (iU3 == 39) {
                    c();
                    this.f5198h = 12;
                    return 12;
                }
                if (iU3 == 125) {
                    if (i3 == 5) {
                        throw K("Expected name");
                    }
                    this.f5198h = 2;
                    return 2;
                }
                c();
                this.f5194d--;
                if (!n((char) iU3)) {
                    throw K("Expected name");
                }
                this.f5198h = 14;
                return 14;
            }
            if (i3 == 4) {
                iArr[i2 - 1] = 5;
                int iU4 = u(true);
                if (iU4 != 58) {
                    if (iU4 != 61) {
                        throw K("Expected ':'");
                    }
                    c();
                    if (this.f5194d < this.f5195e || h(1)) {
                        char[] cArr = this.f5193c;
                        int i4 = this.f5194d;
                        if (cArr[i4] == '>') {
                            this.f5194d = i4 + 1;
                        }
                    }
                }
            } else if (i3 == 6) {
                if (this.f5192b) {
                    d();
                }
                this.f5202l[this.f5203m - 1] = 7;
            } else if (i3 == 7) {
                if (u(false) == -1) {
                    this.f5198h = 17;
                    return 17;
                }
                c();
                this.f5194d--;
            } else if (i3 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iU5 = u(true);
        if (iU5 == 34) {
            this.f5198h = 9;
            return 9;
        }
        if (iU5 == 39) {
            c();
            this.f5198h = 8;
            return 8;
        }
        if (iU5 != 44 && iU5 != 59) {
            if (iU5 == 91) {
                this.f5198h = 3;
                return 3;
            }
            if (iU5 != 93) {
                if (iU5 == 123) {
                    this.f5198h = 1;
                    return 1;
                }
                this.f5194d--;
                int iA = A();
                if (iA != 0) {
                    return iA;
                }
                int iB = B();
                if (iB != 0) {
                    return iB;
                }
                if (!n(this.f5193c[this.f5194d])) {
                    throw K("Expected value");
                }
                c();
                this.f5198h = 10;
                return 10;
            }
            if (i3 == 1) {
                this.f5198h = 4;
                return 4;
            }
        }
        if (i3 != 1 && i3 != 2) {
            throw K("Unexpected value");
        }
        c();
        this.f5194d--;
        this.f5198h = 7;
        return 7;
    }

    public void f() throws IOException {
        int iE = this.f5198h;
        if (iE == 0) {
            iE = e();
        }
        if (iE != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + z() + o());
        }
        int i2 = this.f5203m;
        this.f5203m = i2 - 1;
        int[] iArr = this.f5205o;
        int i3 = i2 - 2;
        iArr[i3] = iArr[i3] + 1;
        this.f5198h = 0;
    }

    public void g() throws IOException {
        int iE = this.f5198h;
        if (iE == 0) {
            iE = e();
        }
        if (iE != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + z() + o());
        }
        int i2 = this.f5203m;
        int i3 = i2 - 1;
        this.f5203m = i3;
        this.f5204n[i3] = null;
        int[] iArr = this.f5205o;
        int i4 = i2 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.f5198h = 0;
    }

    public String i() {
        return j(false);
    }

    public String k() {
        return j(true);
    }

    public boolean l() throws IOException {
        int iE = this.f5198h;
        if (iE == 0) {
            iE = e();
        }
        return (iE == 2 || iE == 4 || iE == 17) ? false : true;
    }

    public final boolean m() {
        return this.f5192b;
    }

    String o() {
        return " at line " + (this.f5196f + 1) + " column " + ((this.f5194d - this.f5197g) + 1) + " path " + i();
    }

    public boolean p() throws IOException {
        int iE = this.f5198h;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 5) {
            this.f5198h = 0;
            int[] iArr = this.f5205o;
            int i2 = this.f5203m - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        }
        if (iE == 6) {
            this.f5198h = 0;
            int[] iArr2 = this.f5205o;
            int i3 = this.f5203m - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + z() + o());
    }

    public double q() throws IOException, NumberFormatException {
        int iE = this.f5198h;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 15) {
            this.f5198h = 0;
            int[] iArr = this.f5205o;
            int i2 = this.f5203m - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f5199i;
        }
        if (iE == 16) {
            this.f5201k = new String(this.f5193c, this.f5194d, this.f5200j);
            this.f5194d += this.f5200j;
        } else if (iE == 8 || iE == 9) {
            this.f5201k = w(iE == 8 ? '\'' : '\"');
        } else if (iE == 10) {
            this.f5201k = y();
        } else if (iE != 11) {
            throw new IllegalStateException("Expected a double but was " + z() + o());
        }
        this.f5198h = 11;
        double d2 = Double.parseDouble(this.f5201k);
        if (!this.f5192b && (Double.isNaN(d2) || Double.isInfinite(d2))) {
            throw new d("JSON forbids NaN and infinities: " + d2 + o());
        }
        this.f5201k = null;
        this.f5198h = 0;
        int[] iArr2 = this.f5205o;
        int i3 = this.f5203m - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return d2;
    }

    public int r() throws IOException, NumberFormatException {
        int iE = this.f5198h;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 15) {
            long j2 = this.f5199i;
            int i2 = (int) j2;
            if (j2 == i2) {
                this.f5198h = 0;
                int[] iArr = this.f5205o;
                int i3 = this.f5203m - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new NumberFormatException("Expected an int but was " + this.f5199i + o());
        }
        if (iE == 16) {
            this.f5201k = new String(this.f5193c, this.f5194d, this.f5200j);
            this.f5194d += this.f5200j;
        } else {
            if (iE != 8 && iE != 9 && iE != 10) {
                throw new IllegalStateException("Expected an int but was " + z() + o());
            }
            if (iE == 10) {
                this.f5201k = y();
            } else {
                this.f5201k = w(iE == 8 ? '\'' : '\"');
            }
            try {
                int i4 = Integer.parseInt(this.f5201k);
                this.f5198h = 0;
                int[] iArr2 = this.f5205o;
                int i5 = this.f5203m - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return i4;
            } catch (NumberFormatException unused) {
            }
        }
        this.f5198h = 11;
        double d2 = Double.parseDouble(this.f5201k);
        int i6 = (int) d2;
        if (i6 != d2) {
            throw new NumberFormatException("Expected an int but was " + this.f5201k + o());
        }
        this.f5201k = null;
        this.f5198h = 0;
        int[] iArr3 = this.f5205o;
        int i7 = this.f5203m - 1;
        iArr3[i7] = iArr3[i7] + 1;
        return i6;
    }

    public long s() throws IOException, NumberFormatException {
        int iE = this.f5198h;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 15) {
            this.f5198h = 0;
            int[] iArr = this.f5205o;
            int i2 = this.f5203m - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f5199i;
        }
        if (iE == 16) {
            this.f5201k = new String(this.f5193c, this.f5194d, this.f5200j);
            this.f5194d += this.f5200j;
        } else {
            if (iE != 8 && iE != 9 && iE != 10) {
                throw new IllegalStateException("Expected a long but was " + z() + o());
            }
            if (iE == 10) {
                this.f5201k = y();
            } else {
                this.f5201k = w(iE == 8 ? '\'' : '\"');
            }
            try {
                long j2 = Long.parseLong(this.f5201k);
                this.f5198h = 0;
                int[] iArr2 = this.f5205o;
                int i3 = this.f5203m - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return j2;
            } catch (NumberFormatException unused) {
            }
        }
        this.f5198h = 11;
        double d2 = Double.parseDouble(this.f5201k);
        long j3 = (long) d2;
        if (j3 != d2) {
            throw new NumberFormatException("Expected a long but was " + this.f5201k + o());
        }
        this.f5201k = null;
        this.f5198h = 0;
        int[] iArr3 = this.f5205o;
        int i4 = this.f5203m - 1;
        iArr3[i4] = iArr3[i4] + 1;
        return j3;
    }

    public String t() throws IOException {
        String strW;
        int iE = this.f5198h;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 14) {
            strW = y();
        } else if (iE == 12) {
            strW = w('\'');
        } else {
            if (iE != 13) {
                throw new IllegalStateException("Expected a name but was " + z() + o());
            }
            strW = w('\"');
        }
        this.f5198h = 0;
        this.f5204n[this.f5203m - 1] = strW;
        return strW;
    }

    public String toString() {
        return getClass().getSimpleName() + o();
    }

    public void v() throws IOException {
        int iE = this.f5198h;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 7) {
            this.f5198h = 0;
            int[] iArr = this.f5205o;
            int i2 = this.f5203m - 1;
            iArr[i2] = iArr[i2] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + z() + o());
    }

    public String x() throws IOException {
        String str;
        int iE = this.f5198h;
        if (iE == 0) {
            iE = e();
        }
        if (iE == 10) {
            str = y();
        } else if (iE == 8) {
            str = w('\'');
        } else if (iE == 9) {
            str = w('\"');
        } else if (iE == 11) {
            str = this.f5201k;
            this.f5201k = null;
        } else if (iE == 15) {
            str = Long.toString(this.f5199i);
        } else {
            if (iE != 16) {
                throw new IllegalStateException("Expected a string but was " + z() + o());
            }
            str = new String(this.f5193c, this.f5194d, this.f5200j);
            this.f5194d += this.f5200j;
        }
        this.f5198h = 0;
        int[] iArr = this.f5205o;
        int i2 = this.f5203m - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    public EnumC0264b z() throws IOException {
        int iE = this.f5198h;
        if (iE == 0) {
            iE = e();
        }
        switch (iE) {
            case 1:
                return EnumC0264b.BEGIN_OBJECT;
            case 2:
                return EnumC0264b.END_OBJECT;
            case 3:
                return EnumC0264b.BEGIN_ARRAY;
            case 4:
                return EnumC0264b.END_ARRAY;
            case 5:
            case 6:
                return EnumC0264b.BOOLEAN;
            case 7:
                return EnumC0264b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC0264b.STRING;
            case 12:
            case 13:
            case 14:
                return EnumC0264b.NAME;
            case 15:
            case 16:
                return EnumC0264b.NUMBER;
            case 17:
                return EnumC0264b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }
}
