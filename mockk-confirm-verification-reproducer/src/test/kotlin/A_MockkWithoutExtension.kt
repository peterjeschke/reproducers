import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Test
import java.util.concurrent.Callable
import kotlin.test.assertEquals

class A_MockkWithoutExtension {
    @Test
    fun `this mocks without using the MockKExtension`() {
        val mock = mockk<Callable<String>>()
        every { mock.call() } returns "mock"

        assertEquals("mock", mock.call())
    }
}
