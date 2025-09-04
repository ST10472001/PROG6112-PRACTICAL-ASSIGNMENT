/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.mycompany.prog_s2_assign.SeriesModel;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author lab_services_student
 */
public class testSeries {
    
    public testSeries() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
        series.seriesList.clear();  // reset before each test
    }
    
    @AfterEach
    public void tearDown() {
    }

     @Test
    void testAddSeries() {
        SeriesModel s = new SeriesModel("1", "Breaking Bad", "18", "62");
        series.seriesList.add(s);

        assertEquals(1, series.seriesList.size());
        assertEquals("Breaking Bad", series.seriesList.get(0).SeriesName);
    }

    @Test
    void testSearchSeriesFound() {
        SeriesModel s = new SeriesModel("2", "Stranger Things", "16", "34");
        series.seriesList.add(s);

        Optional<SeriesModel> found = series.seriesList.stream()
                .filter(x -> x.SeriesId.equals("2"))
                .findFirst();

        assertTrue(found.isPresent());
        assertEquals("Stranger Things", found.get().SeriesName);
    }

    @Test
    void testSearchSeriesNotFound() {
        SeriesModel s = new SeriesModel("3", "Game of Thrones", "18", "73");
        series.seriesList.add(s);

        Optional<SeriesModel> found = series.seriesList.stream()
                .filter(x -> x.SeriesId.equals("999"))
                .findFirst();

        assertFalse(found.isPresent());
    }

    @Test
    void testUpdateSeries() {
        SeriesModel s = new SeriesModel("4", "Vikings", "18", "60");
        series.seriesList.add(s);

        // simulate update
        s.SeriesName = "Vikings: Valhalla";
        s.SeriesAge = "16";
        s.SeriesNumberOfEpisodes = "30";

        assertEquals("Vikings: Valhalla", series.seriesList.get(0).SeriesName);
        assertEquals("16", series.seriesList.get(0).SeriesAge);
        assertEquals("30", series.seriesList.get(0).SeriesNumberOfEpisodes);
    }

    @Test
    void testDeleteSeries() {
        SeriesModel s = new SeriesModel("5", "The Witcher", "18", "24");
        series.seriesList.add(s);

        series.seriesList.removeIf(x -> x.SeriesId.equals("5"));

        assertTrue(series.seriesList.isEmpty());
    }

    @Test
    void testSeriesReport() {
        SeriesModel s1 = new SeriesModel("6", "Dark", "16", "26");
        SeriesModel s2 = new SeriesModel("7", "Money Heist", "18", "41");

        series.seriesList.addAll(Arrays.asList(s1, s2));

        assertEquals(2, series.seriesList.size());
        assertEquals("Dark", series.seriesList.get(0).SeriesName);
        assertEquals("Money Heist", series.seriesList.get(1).SeriesName);
    }
}
