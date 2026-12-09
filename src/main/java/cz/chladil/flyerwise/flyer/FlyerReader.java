package cz.chladil.flyerwise.flyer;

public interface FlyerReader {

    ExtractedFlyer read(byte[] pdf);
}
