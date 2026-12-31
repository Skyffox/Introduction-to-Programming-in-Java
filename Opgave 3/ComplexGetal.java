/*
 * ComplexGetal.java:
 * - Deze klasse bevat alle methodes voor de complexe getallen. Dit zijn enkele
 *   simpele berekeningen zoals optellen en aftrekken.
 * - Deze complexe getallen zijn getallen die overeenkomen met een punt uit een
 *   vlak. Een complex getal is een paar reële getallen a en b, dat weergegeven
 *   wordt als a + bi. Hierin is i een bijzonder complex getal, de imaginaire
 *   eenheid, met als eigenschap i^2 = -1. Onze complexe getallen zullen er als
 *   volgt uitzien: a + bi = p/q + (r/s)i. Hierin is p/q het reële deel van het
 *   complexe getal en r/s is het imaginaire deel.
 */

public class ComplexGetal {
    private final Breuk re;
    private final Breuk im;

    ComplexGetal(Breuk re, Breuk im) {
        this.re = re;
        this.im = im;
    }

    /* Maakt het complexe getal tellerRe/noemerRe + (tellerIm/noemerIm)i. */
    ComplexGetal(int tellerRe, int noemerRe, int tellerIm, int noemerIm) {
        this(new Breuk(tellerRe, noemerRe), new Breuk(tellerIm, noemerIm));
    }

    /* Telt de reële delen en de imaginaire delen apart bij elkaar op. */
    ComplexGetal telOp(ComplexGetal cg) {
        return new ComplexGetal(re.telOp(cg.re), im.telOp(cg.im));
    }

    /* Trekt het meegegeven getal van dit getal af. */
    ComplexGetal trekAf(ComplexGetal cg) {
        return new ComplexGetal(re.trekAf(cg.re), im.trekAf(cg.im));
    }

    /* (a + bi)(c + di) = (ac - bd) + (ad + bc)i */
    ComplexGetal vermenigvuldig(ComplexGetal cg) {
        Breuk nieuweRe = re.vermenigvuldig(cg.re).trekAf(im.vermenigvuldig(cg.im));
        Breuk nieuweIm = re.vermenigvuldig(cg.im).telOp(im.vermenigvuldig(cg.re));
        return new ComplexGetal(nieuweRe, nieuweIm);
    }

    /* Deelt dit getal door het meegegeven getal: vermenigvuldig met het omgekeerde. */
    ComplexGetal deel(ComplexGetal cg) {
        return vermenigvuldig(cg.omgekeerde());
    }

    /*
     * 1 / (a + bi) = (a - bi) / (a^2 + b^2)
     * Dit krijg je door de teller en de noemer met (a - bi) te vermenigvuldigen,
     * daardoor verdwijnt de i uit de noemer.
     */
    ComplexGetal omgekeerde() {
        Breuk noemer = re.vermenigvuldig(re).telOp(im.vermenigvuldig(im));
        return new ComplexGetal(re.deel(noemer), new Breuk(0).trekAf(im).deel(noemer));
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ComplexGetal)) {
            return false;
        }
        ComplexGetal getal = (ComplexGetal) object;
        return re.equals(getal.re) && im.equals(getal.im);
    }

    @Override
    public int hashCode() {
        return 31 * re.hashCode() + im.hashCode();
    }

    @Override
    public String toString() {
        return re + " + " + im + "i";
    }
}
