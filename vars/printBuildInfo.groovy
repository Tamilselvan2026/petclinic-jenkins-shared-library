def call() {

    echo "================================"
    echo "Shared Library: Build Information"
    echo "================================"

    echo "Job Name: ${env.JOB_NAME}"
    echo "Build Number: ${env.BUILD_NUMBER}"
    echo "Build ID: ${env.BUILD_ID}"
    echo "Workspace: ${env.WORKSPACE}"

    echo "Shared Library executed successfully!"

}
