import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;

public class SignInPresenterTest {

    @Mock
    private SignInView mockView;

    @Mock
    private GeneralAccount mockAccount;

    private SignInPresenter presenter;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        presenter = new SignInPresenter(mockView);
    }

    @Test
    public void handleSignIn_emptyFields_showsErrorMessage() {
        // Δοκιμή για κενά πεδία
        String username = "";
        String password = "";

        presenter.handleSignIn(username, password);

        verify(mockView).showSignInError("Please fill in all fields");
    }

    @Test
    public void handleSignIn_invalidUsernameOrPassword_showsErrorMessage() {
        // Δοκιμή για λάθος username ή password
        String username = "testUser";
        String password = "incorrectPassword";

        // Μοκάρουμε τον έλεγχο του λογαριασμού
        when(GeneralAccount.getAccount(username)).thenReturn(mockAccount);
        when(mockAccount.getPassword()).thenReturn("correctPassword");

        presenter.handleSignIn(username, password);

        verify(mockView).showSignInError("Invalid username or password");
    }

    @Test
    public void handleSignIn_validCredentials_showsSuccessMessage() {
        // Δοκιμή για σωστά credentials
        String username = "testUser";
        String password = "correctPassword";

        // Μοκάρουμε τον έλεγχο του λογαριασμού
        when(GeneralAccount.getAccount(username)).thenReturn(mockAccount);
        when(mockAccount.getPassword()).thenReturn(password);

        presenter.handleSignIn(username, password);

        verify(mockView).showSignInSuccess(username);
    }

    @Test
    public void navigateToRegister_navigatesToRegisterActivity() {
        // Έλεγχος αν το κουμπί "Register" οδηγεί στην οθόνη εγγραφής
        presenter.navigateToRegister();

        verify(mockView).navigateToRegister();
    }
}
