package kz.atu.lab14;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SmartphoneServiceTest {

    @Test
    void acceptsBoundaryPrices() {
        SmartphoneService service = new SmartphoneService();
        int initialSize = service.getAll().size();

        service.addSmartphone("Galaxy S26 Ultra", "Samsung", "512 ГБ", "Титановый чёрный", 50_000.0);
        service.addSmartphone("Galaxy Z TriFold", "Samsung", "1 ТБ", "Чёрный", 2_500_000.0);

        assertEquals(initialSize + 2, service.getAll().size());
    }

    @Test
    void rejectsOutOfRangeAndNonFinitePrices() {
        SmartphoneService service = new SmartphoneService();

        assertThrows(IllegalArgumentException.class,
                () -> service.addSmartphone("Model A", "Samsung", "256 ГБ", "Чёрный", 49_999.99));
        assertThrows(IllegalArgumentException.class,
                () -> service.addSmartphone("Model B", "Samsung", "256 ГБ", "Чёрный", 2_500_000.01));
        assertThrows(IllegalArgumentException.class,
                () -> service.addSmartphone("Model C", "Samsung", "256 ГБ", "Чёрный", Double.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> service.addSmartphone("Model D", "Samsung", "256 ГБ", "Чёрный", Double.POSITIVE_INFINITY));
    }

    @Test
    void rejectsEmptyModelOrColor() {
        SmartphoneService service = new SmartphoneService();

        assertThrows(IllegalArgumentException.class,
                () -> service.addSmartphone("  ", "Samsung", "256 ГБ", "Чёрный", 500_000));
        assertThrows(IllegalArgumentException.class,
                () -> service.addSmartphone("Galaxy S26", "Samsung", "256 ГБ", " ", 500_000));
    }

    @Test
    void updatesAndDeletesSmartphone() {
        SmartphoneService service = new SmartphoneService();
        Smartphone first = service.getAll().get(0);

        service.updateSmartphone(0, "Galaxy S26 Ultra", "Samsung", "1 ТБ", "Титановый серый", 950_000);
        assertEquals("1 ТБ", service.getAll().get(0).getStorage());
        assertEquals(950_000, service.getAll().get(0).getPriceKzt());

        service.deleteSmartphone(first);
        assertFalse(service.getAll().contains(first));
    }
}