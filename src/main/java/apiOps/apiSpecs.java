package apiOps;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class apiSpecs {

    RequestSpecification reqSpec;
    ResponseSpecification respSpec;

    apiSpecs() {
        this.respSpec=null;
        this.reqSpec=null;
    }

    apiSpecs(RequestSpecification reqSpec, ResponseSpecification respSpec){
        this.reqSpec = reqSpec;
        this.respSpec = respSpec;
    }

    public void setBaseURI(String baseURI) {
        reqSpec.baseUri(baseURI);
    }

    public void setContentType(String contentType) {
        reqSpec.contentType(contentType);
    }

    public void setBody(String body) {
        reqSpec.body(body);
    }

    public Response hitMethod(String method, String url) {
        Response response= null;
        switch (method.toLowerCase()) {
            case "post": response = reqSpec.post(url);
                break;
            case "put": response = reqSpec.put(url);
                break;
            case "delete": response = reqSpec.delete(url);
                break;
            case "get":
            default: response = reqSpec.get(url);
                    break;
        }
        return response;
    }


}
