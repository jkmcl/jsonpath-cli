package jkml;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class CommandProcessorTests {

	private static final Logger logger = LoggerFactory.getLogger(CommandProcessorTests.class);

	private final CommandProcessor processor = new CommandProcessor();

	@BeforeEach
	void beforeEach(TestInfo testInfo) {
		logger.info("# Start of test: {}", testInfo.getDisplayName());
	}

	@Test
	void testRun_noArg() {
		assertEquals(CommandProcessor.SUCCESS, processor.run());
	}

	@Test
	void testRun_string() {
		assertEquals(CommandProcessor.SUCCESS, processor.run("-p", "$", "-s", "{}", "--pretty"));
	}

	@Test
	void testRun_file() {
		assertEquals(CommandProcessor.SUCCESS, processor.run("-p", "$", "-f", "src/test/resources/example.json"));
	}

	@Test
	void testRun_invalidArg() {
		assertEquals(CommandProcessor.FAILURE, processor.run("--noSuchArg"));
	}

	@Test
	void testRun_exception() {
		var cp = new CommandProcessor();
		assertEquals(CommandProcessor.FAILURE, cp.run("-p", "$", "-f", "src/test/resources/noSuchFile.json"));
	}

}
