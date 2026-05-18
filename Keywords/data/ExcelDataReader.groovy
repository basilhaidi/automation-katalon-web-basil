package data

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.reader.ExcelFactory
import com.kms.katalon.core.util.KeywordUtil

public class ExcelDataReader {

	@Keyword
	static List<HashMap<String, String>> readExcel(
		String fileName,
		String sheetName,
		boolean useHeader
	) {

		List<HashMap<String, String>> result = []
		String filePath = RunConfiguration.getProjectDir() + "/DataSet/" + fileName

		try {
			TestData data = ExcelFactory.getExcelDataWithDefaultSheet(
				filePath,
				sheetName,
				useHeader
			)

			List<List<Object>> allData = data.getAllData()
			String[] headers = data.getColumnNames()

			for (List<Object> row : allData) {
				HashMap<String, String> rowMap = [:]

				for (int i = 0; i < headers.length; i++) {

					Object cellValue = (row.size() > i) ? row[i] : null

					String value = cellValue == null
						? ""
						: cellValue.toString().trim()

					rowMap.put(headers[i], value)
				}

				result.add(rowMap)
			}

		} catch (Exception e) {
			KeywordUtil.markFailedAndStop(
				"Failed to read Excel data: " + e.getMessage()
			)
		}

		return result
	}
}
