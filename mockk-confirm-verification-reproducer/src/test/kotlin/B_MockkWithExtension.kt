import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.junit5.MockKExtension
import io.mockk.junit5.MockKExtension.ConfirmVerification
import io.mockk.verify
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import java.util.concurrent.Callable
import kotlin.test.assertEquals

@ConfirmVerification
@ExtendWith(MockKExtension::class)
class B_MockkWithExtension {
    @MockK
    lateinit var mock: Callable<String>

    @Test
    fun `this mocks with the MockKExtension`() {
        every { mock.call() } returns "mock"

        assertEquals("mock", mock.call())
        verify { mock.call() }
    }
}
