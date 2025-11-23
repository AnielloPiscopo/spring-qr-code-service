package qrcodeapi.pojo.resource;

public class ErrorResource {
    private String error;

    public ErrorResource() {
    }

    public ErrorResource(String error) {
        this.error = error;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    @Override
    public String toString() {
        return "ErrorResource{" +
                "error='" + error + '\'' +
                '}';
    }
}
