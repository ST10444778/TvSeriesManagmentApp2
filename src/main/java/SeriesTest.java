/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

//Reference List
// 1. loch, J. (2018). Effective Java (3rd ed.). Addison-Wesley.
// 2. Farrell, J. (2023). Java Programming (10th ed.). Cengage Learning.
// 3. DeepSeek. (2024). DeepSeek Chat (Sep 4 version) 
//4. The Independent Institute of Education (The IIE). (2024). Varsity College
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// SeriesTest.java
public class SeriesTest {

    private Series seriesManager;  // open AI was used here 

    // This method runs before each test, setting up a fresh environment
    @BeforeEach
    void setUp() {     // IIE VARSITY COLLEGE
        seriesManager = new Series();
        // Add a test series for tests that need existing data
        SeriesModel testSeries = new SeriesModel("101", "Test Series", "12", "10");
        seriesManager.addSeriesForTest(testSeries);
    }

    // Test Purpose: To supply the series id to the series searching method. The test will determine that the correct series data has been returned.
    @Test
    void TestSearchSeries() {         // IIE VARSITY COLLEGE
        // Act: Search for the series we added in setUp()
        SeriesModel foundSeries = seriesManager.SearchSeries("101");

        // Assert: Verify the correct series was found and its data is correct
        assertNotNull(foundSeries, "Series should be found");
        assertEquals("101", foundSeries.SeriesId);
        assertEquals("Test Series", foundSeries.SeriesName);
        assertEquals("12", foundSeries.SeriesAge);
        assertEquals("10", foundSeries.SeriesNumberOfEpisodes);
    }

    // Test Purpose: To supply an incorrect series id to the series searching method. The test will determine that no series was found.
    @Test
    void TestSearchSeries_SeriesNotFound() {  //openAi was used here
        // Act: Search for a series that doesn't exist
        SeriesModel foundSeries = seriesManager.SearchSeries("999");

        // Assert: Verify that no series was found (result should be null)
        assertNull(foundSeries, "Series should not be found");
    }

    // Test Purpose: To supply the Series id to the update series method. The test will determine that the series has been successfully updated.
    @Test
    void TestUpdateSeries() {        // IIE VARSITY COLLEGE
        // Act: Update the series with new data
        boolean isUpdated = seriesManager.UpdateSeries("101", "Updated Name", "15", "20");

        // Assert: Verify the update was reported as successful
        assertTrue(isUpdated, "Series should be updated successfully");

        // Verify the data was actually changed in the manager
        SeriesModel updatedSeries = seriesManager.SearchSeries("101");
        assertNotNull(updatedSeries);
        assertEquals("Updated Name", updatedSeries.SeriesName);
        assertEquals("15", updatedSeries.SeriesAge);
        assertEquals("20", updatedSeries.SeriesNumberOfEpisodes);
    }

    // Test Purpose: To supply the series id to the delete series method. The test will determine that the series has been successfully deleted.
    @Test
    void TestDeleteSeries() {          // IIE VARSITY COLLEGE
        // Arrange: Check the series is there before deletion
        assertEquals(1, seriesManager.getSeriesCount(), "Should have 1 series before deletion");

        // Act: Delete the series
        boolean isDeleted = seriesManager.DeleteSeries("101");

        // Assert: Verify the deletion was reported as successful and the series is gone
        assertTrue(isDeleted, "Series should be deleted successfully");
        assertEquals(0, seriesManager.getSeriesCount(), "Should have 0 series after deletion");
        assertNull(seriesManager.SearchSeries("101"), "Series should no longer be found");
    }

    // Test Purpose: To supply an incorrect series id to the delete series method. The test will determine that the series has not been deleted.
    @Test
    void TestDeleteSeries_SeriesNotFound() {           // IIE VARSITY COLLEGE
        // Arrange: Remember the initial count
        int initialCount = seriesManager.getSeriesCount();

        // Act: Try to delete a series that doesn't exist
        boolean isDeleted = seriesManager.DeleteSeries("999");

        // Assert: Verify the deletion failed and the count remains unchanged
        assertFalse(isDeleted, "Deletion should fail for a non-existent series");
        assertEquals(initialCount, seriesManager.getSeriesCount(), "Series count should not change");
    }

    // Test Purpose: To supply a valid series age restriction to the series age restriction method. The test will determine that the series age restriction is valid.
    @Test
    void TestSeriesAgeRestriction_AgeValid() {          // IIE VARSITY COLLEGE
        // Test various valid ages (boundary values and a middle value)
        assertTrue(Series.isValidAgeString("2"), "Age 2 should be valid");
        assertTrue(Series.isValidAgeString("10"), "Age 10 should be valid");
        assertTrue(Series.isValidAgeString("18"), "Age 18 should be valid");
    }

    // Test Purpose: To supply an invalid series age restriction to the series age restriction method. The test will determine that the series age is invalid.
    @Test
    void TestSeriesAgeRestriction_SeriesAgeInValid() {        // IIE VARSITY COLLEGE
        // Test various invalid ages: too low, too high, and non-numeric
        assertFalse(Series.isValidAgeString("1"), "Age 1 should be invalid (too low)");
        assertFalse(Series.isValidAgeString("19"), "Age 19 should be invalid (too high)");
        assertFalse(Series.isValidAgeString("0"), "Age 0 should be invalid");
        assertFalse(Series.isValidAgeString("100"), "Age 100 should be invalid");
        assertFalse(Series.isValidAgeString("abc"), "Non-numeric input should be invalid");
        assertFalse(Series.isValidAgeString(""), "Empty input should be invalid");
        assertFalse(Series.isValidAgeString("12a"), "Alphanumeric input should be invalid");
    }
}